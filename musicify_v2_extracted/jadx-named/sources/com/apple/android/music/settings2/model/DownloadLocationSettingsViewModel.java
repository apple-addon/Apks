package com.apple.android.music.settings2.model;

import ai.C8540q;
import ai.C8541r;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Environment;
import android.os.StatFs;
import android.text.format.Formatter;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import bi.C10075n;
import bi.C10076o;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.download.EnumC12368g;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.download.events.ExternalSDCardMountedEvent;
import com.apple.android.music.download.events.ExternalSDCardUnmountedEvent;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.settings.events.MediaTransferProgressEvent;
import com.apple.android.music.settings.events.MediaTransferStatusEvent;
import com.apple.android.music.settings.services.MediaTransferService;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p118F9.C1364j;
import p195J3.C2448C;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p388Sa.C5812q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p712ja.C19374E0;
import p712ja.C19383J;
import p753lh.C20390b;
import p803oi.InterfaceC21237p;
import p870s8.C23128j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 62\u00020\u0001:\u000278B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u0014J\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020 ¢\u0006\u0004\b\u001e\u0010!J\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\"¢\u0006\u0004\b\u001e\u0010#J\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020$¢\u0006\u0004\b\u001e\u0010%R\u0017\u0010'\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001f\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00069"}, m26487d2 = {"Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "summaryOverride", "", "reload", "(Ljava/lang/String;)V", "Lcom/apple/android/music/download/g;", "location", "onLocationSelected", "(Lcom/apple/android/music/download/g;)V", "destination", "startTransferService", "freeSpaceSummary", "(Lcom/apple/android/music/download/g;)Ljava/lang/String;", "onCleared", "()V", "Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;", "currentState", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;)Ljava/util/List;", "onDownloadInProgressDialogDismissed", "Lcom/apple/android/music/settings/events/MediaTransferProgressEvent;", "event", "onEventMainThread", "(Lcom/apple/android/music/settings/events/MediaTransferProgressEvent;)V", "Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;", "(Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;)V", "Lcom/apple/android/music/download/events/ExternalSDCardUnmountedEvent;", "(Lcom/apple/android/music/download/events/ExternalSDCardUnmountedEvent;)V", "Lcom/apple/android/music/download/events/ExternalSDCardMountedEvent;", "(Lcom/apple/android/music/download/events/ExternalSDCardMountedEvent;)V", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "LNj/r0;", "reloadJob", "LNj/r0;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DownloadLocationSettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "DownloadLocationSettingsViewModel";
    private final InterfaceC4871j0<C15030b> _state;
    private InterfaceC4124r0 reloadJob;
    private final C19374E0 settingsManager;
    private final InterfaceC4899x0<C15030b> state;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15030b {

        /* JADX INFO: renamed from: a */
        public final EnumC12368g f51076a;

        /* JADX INFO: renamed from: b */
        public final boolean f51077b;

        /* JADX INFO: renamed from: c */
        public final String f51078c;

        /* JADX INFO: renamed from: d */
        public final boolean f51079d;

        public C15030b(EnumC12368g selected, boolean z10, String summary, boolean z11) {
            C19981l.m26525g(selected, "selected");
            C19981l.m26525g(summary, "summary");
            this.f51076a = selected;
            this.f51077b = z10;
            this.f51078c = summary;
            this.f51079d = z11;
        }

        /* JADX INFO: renamed from: a */
        public static C15030b m19032a(C15030b c15030b, EnumC12368g selected, boolean z10, String summary, boolean z11, int i10) {
            if ((i10 & 1) != 0) {
                selected = c15030b.f51076a;
            }
            if ((i10 & 2) != 0) {
                z10 = c15030b.f51077b;
            }
            if ((i10 & 4) != 0) {
                summary = c15030b.f51078c;
            }
            if ((i10 & 8) != 0) {
                z11 = c15030b.f51079d;
            }
            C19981l.m26525g(selected, "selected");
            C19981l.m26525g(summary, "summary");
            return new C15030b(selected, z10, summary, z11);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C15030b)) {
                return false;
            }
            C15030b c15030b = (C15030b) obj;
            return this.f51076a == c15030b.f51076a && this.f51077b == c15030b.f51077b && C19981l.m26521c(this.f51078c, c15030b.f51078c) && this.f51079d == c15030b.f51079d;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f51079d) + C2448C.m3853a(C1364j.m2296b(this.f51076a.hashCode() * 31, 31, this.f51077b), 31, this.f51078c);
        }

        public final String toString() {
            return "DownloadLocationUiState(selected=" + this.f51076a + ", hasSdCard=" + this.f51077b + ", summary=" + this.f51078c + ", isDownloadInProgressDialogShown=" + this.f51079d + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C15031c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f51080a;

        static {
            int[] iArr = new int[EnumC12368g.values().length];
            try {
                iArr[EnumC12368g.SDCARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f51080a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$reload$1", m24904f = "DownloadLocationSettingsViewModel.kt", m24905l = {108}, m24906m = "invokeSuspend")
    public static final class C15032d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51081a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f51083c;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$d$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$reload$1$snapshot$1", m24904f = "DownloadLocationSettingsViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C15030b>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ String f51084a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ DownloadLocationSettingsViewModel f51085b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DownloadLocationSettingsViewModel downloadLocationSettingsViewModel, String str, Continuation continuation) {
                super(2, continuation);
                this.f51084a = str;
                this.f51085b = downloadLocationSettingsViewModel;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f51085b, this.f51084a, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C15030b> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                EnumC12368g enumC12368gM25687c = C19383J.m25687c();
                boolean z10 = C23128j.m29426g() != null;
                String strFreeSpaceSummary = this.f51084a;
                if (strFreeSpaceSummary == null) {
                    strFreeSpaceSummary = this.f51085b.freeSpaceSummary(enumC12368gM25687c);
                }
                return new C15030b(enumC12368gM25687c, z10, strFreeSpaceSummary, false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15032d(String str, Continuation<? super C15032d> continuation) {
            super(2, continuation);
            this.f51083c = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DownloadLocationSettingsViewModel.this.new C15032d(this.f51083c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15032d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object value;
            C15030b c15030bM19032a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51081a;
            DownloadLocationSettingsViewModel downloadLocationSettingsViewModel = DownloadLocationSettingsViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C7858c c7858c = C4087Y.f13770a;
                ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                a aVar = new a(downloadLocationSettingsViewModel, this.f51083c, null);
                this.f51081a = 1;
                obj = C4101g.m6224f(executorC7857b, aVar, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C15030b c15030b = (C15030b) obj;
            InterfaceC4871j0 interfaceC4871j0 = downloadLocationSettingsViewModel._state;
            do {
                value = interfaceC4871j0.getValue();
                C15030b c15030b2 = (C15030b) value;
                if (c15030b2 != null) {
                    c15030bM19032a = C15030b.m19032a(c15030b2, c15030b.f51076a, c15030b.f51077b, c15030b.f51078c, false, 8);
                } else {
                    c15030bM19032a = c15030b;
                }
            } while (!interfaceC4871j0.compareAndSet(value, c15030bM19032a));
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadLocationSettingsViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).m15187e();
        C4901y0 c4901y0M7132a = C4903z0.m7132a(null);
        this._state = c4901y0M7132a;
        this.state = C12947Q0.m16676f(c4901y0M7132a);
        C20390b.m26863b().m26871j(0, this, false);
        reload$default(this, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String freeSpaceSummary(EnumC12368g location) {
        long freeSpace;
        if (location == EnumC12368g.SDCARD) {
            try {
                C23128j.a aVarM29424e = C23128j.m29424e();
                freeSpace = aVarM29424e != null ? aVarM29424e.getFreeSpace() : 0L;
            } catch (Exception unused) {
            }
        } else {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            freeSpace = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
        }
        Objects.toString(location);
        Context applicationContext = getApplication().getApplicationContext();
        C23128j c23128j = C23128j.f77228a;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        String fileSize = Formatter.formatFileSize(AppleMusicApplication.C10541a.m15193a(), freeSpace);
        C19981l.m26524f(fileSize, "formatFileSize(...)");
        String string = applicationContext.getString(R.string.storage_space_available, fileSize);
        C19981l.m26524f(string, "getString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$3$lambda$2(DownloadLocationSettingsViewModel downloadLocationSettingsViewModel, EnumC12368g enumC12368g) {
        downloadLocationSettingsViewModel.onLocationSelected(enumC12368g);
        return Unit.f64582a;
    }

    private final void onLocationSelected(EnumC12368g location) {
        C15030b value;
        C15030b c15030b;
        C15030b value2 = this._state.getValue();
        if (value2 == null || location == value2.f51076a || MediaTransferService.f50588f == MediaTransferService.EnumC14813b.ONGOING) {
            return;
        }
        if (!C12357a.m16316l()) {
            startTransferService(location);
            return;
        }
        InterfaceC4871j0<C15030b> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
            c15030b = value;
        } while (!interfaceC4871j0.compareAndSet(value, c15030b != null ? C15030b.m19032a(c15030b, null, false, null, true, 7) : null));
    }

    private final void reload(String summaryOverride) {
        InterfaceC4124r0 interfaceC4124r0 = this.reloadJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.reloadJob = C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15032d(summaryOverride, null), 3);
    }

    public static /* synthetic */ void reload$default(DownloadLocationSettingsViewModel downloadLocationSettingsViewModel, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        downloadLocationSettingsViewModel.reload(str);
    }

    private final void startTransferService(EnumC12368g destination) {
        Context applicationContext = getApplication().getApplicationContext();
        Intent intent = new Intent(applicationContext, (Class<?>) MediaTransferService.class);
        intent.putExtra("media_transfer_event", "value_start_transfer");
        intent.putExtra("destinationLocation", destination.name());
        try {
            applicationContext.startService(intent);
        } catch (IllegalStateException unused) {
        }
    }

    public final List<AbstractC15100b> getPreferenceItems(C15030b currentState) {
        AbstractC15100b.b.g gVar;
        Object objM11033a;
        C19981l.m26525g(currentState, "currentState");
        Resources resources = getApplication().getApplicationContext().getResources();
        String[] stringArray = resources.getStringArray(R.array.download_locations);
        C19981l.m26524f(stringArray, "getStringArray(...)");
        String[] stringArray2 = resources.getStringArray(R.array.download_locations_values);
        C19981l.m26524f(stringArray2, "getStringArray(...)");
        ArrayList arrayList = new ArrayList(stringArray2.length);
        int length = stringArray2.length;
        int i10 = 0;
        while (true) {
            Object obj = null;
            if (i10 >= length) {
                break;
            }
            String str = stringArray2[i10];
            try {
                C19981l.m26522d(str);
                objM11033a = EnumC12368g.valueOf(str);
            } catch (Throwable th2) {
                objM11033a = C8541r.m11033a(th2);
            }
            if (!(objM11033a instanceof C8540q.a)) {
                obj = objM11033a;
            }
            arrayList.add((EnumC12368g) obj);
            i10++;
        }
        ArrayList arrayList2 = new ArrayList();
        int i11 = 0;
        for (Object obj2 : arrayList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C10076o.m14396z();
                throw null;
            }
            EnumC12368g enumC12368g = (EnumC12368g) obj2;
            if (enumC12368g == null) {
                gVar = null;
            } else {
                String strName = (String) C10075n.m14363W(i11, stringArray);
                if (strName == null) {
                    strName = enumC12368g.name();
                }
                gVar = new AbstractC15100b.b.g(strName, enumC12368g == currentState.f51076a, null, currentState.f51077b, false, new C5812q(this, 0, enumC12368g), 20);
            }
            if (gVar != null) {
                arrayList2.add(gVar);
            }
            i11 = i12;
        }
        return C0354c.m568l(new AbstractC15100b.a(null, arrayList2, currentState.f51078c, 51));
    }

    public final C19374E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final InterfaceC4899x0<C15030b> getState() {
        return this.state;
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        C20390b.m26863b().m26873l(this);
        super.onCleared();
    }

    public final void onDownloadInProgressDialogDismissed() {
        C15030b value;
        C15030b c15030b;
        InterfaceC4871j0<C15030b> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
            c15030b = value;
        } while (!interfaceC4871j0.compareAndSet(value, c15030b != null ? C15030b.m19032a(c15030b, null, false, null, false, 7) : null));
    }

    public final void onEventMainThread(MediaTransferProgressEvent event) {
        C15030b value;
        C15030b c15030b;
        C19981l.m26525g(event, "event");
        EnumC12368g enumC12368g = event.f50488b;
        String string = getApplication().getApplicationContext().getString((enumC12368g == null ? -1 : C15031c.f51080a[enumC12368g.ordinal()]) == 1 ? R.string.mediatransfer_transfer_progress_to_sdcard : R.string.mediatransfer_transfer_progress_to_device_storage, Integer.valueOf(event.f50487a), Integer.valueOf(event.f50489c));
        C19981l.m26524f(string, "getString(...)");
        InterfaceC4871j0<C15030b> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
            c15030b = value;
        } while (!interfaceC4871j0.compareAndSet(value, c15030b != null ? C15030b.m19032a(c15030b, null, false, string, false, 11) : null));
    }

    public final void onEventMainThread(ExternalSDCardUnmountedEvent event) {
        C19981l.m26525g(event, "event");
        reload$default(this, null, 1, null);
    }

    public final void onEventMainThread(ExternalSDCardMountedEvent event) {
        C19981l.m26525g(event, "event");
        reload$default(this, null, 1, null);
    }

    public final void onEventMainThread(MediaTransferStatusEvent event) {
        C19981l.m26525g(event, "event");
        reload(getApplication().getApplicationContext().getString(event.f50491b.m18961e()));
    }
}
