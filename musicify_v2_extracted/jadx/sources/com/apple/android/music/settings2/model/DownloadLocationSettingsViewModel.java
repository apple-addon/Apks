package com.apple.android.music.settings2.model;

import F9.j;
import J3.C;
import Nj.C1699g;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.Y;
import Qj.j0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import Sa.C2143q;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Environment;
import android.os.StatFs;
import android.text.format.Formatter;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.download.events.ExternalSDCardMountedEvent;
import com.apple.android.music.download.events.ExternalSDCardUnmountedEvent;
import com.apple.android.music.download.g;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.settings.events.MediaTransferProgressEvent;
import com.apple.android.music.settings.events.MediaTransferStatusEvent;
import com.apple.android.music.settings.services.MediaTransferService;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.q;
import p020ai.r;
import p042bi.n;
import p042bi.o;
import p150gi.e;
import p150gi.i;
import p202ja.E0;
import p202ja.J;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 62\u00020\u0001:\u000278B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u0014J\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020 ¢\u0006\u0004\b\u001e\u0010!J\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\"¢\u0006\u0004\b\u001e\u0010#J\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020$¢\u0006\u0004\b\u001e\u0010%R\u0017\u0010'\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001f\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00069"}, d2 = {"Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "summaryOverride", "", "reload", "(Ljava/lang/String;)V", "Lcom/apple/android/music/download/g;", "location", "onLocationSelected", "(Lcom/apple/android/music/download/g;)V", "destination", "startTransferService", "freeSpaceSummary", "(Lcom/apple/android/music/download/g;)Ljava/lang/String;", "onCleared", "()V", "Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;", "currentState", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;)Ljava/util/List;", "onDownloadInProgressDialogDismissed", "Lcom/apple/android/music/settings/events/MediaTransferProgressEvent;", "event", "onEventMainThread", "(Lcom/apple/android/music/settings/events/MediaTransferProgressEvent;)V", "Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;", "(Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;)V", "Lcom/apple/android/music/download/events/ExternalSDCardUnmountedEvent;", "(Lcom/apple/android/music/download/events/ExternalSDCardUnmountedEvent;)V", "Lcom/apple/android/music/download/events/ExternalSDCardMountedEvent;", "(Lcom/apple/android/music/download/events/ExternalSDCardMountedEvent;)V", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "LNj/r0;", "reloadJob", "LNj/r0;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DownloadLocationSettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "DownloadLocationSettingsViewModel";
    private final j0<b> _state;
    private InterfaceC1721r0 reloadJob;
    private final E0 settingsManager;
    private final x0<b> state;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g f49705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f49706b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f49707c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f49708d;

        public b(g selected, boolean z10, String summary, boolean z11) {
            l.g(selected, "selected");
            l.g(summary, "summary");
            this.f49705a = selected;
            this.f49706b = z10;
            this.f49707c = summary;
            this.f49708d = z11;
        }

        public static b a(b bVar, g selected, boolean z10, String summary, boolean z11, int i10) {
            if ((i10 & 1) != 0) {
                selected = bVar.f49705a;
            }
            if ((i10 & 2) != 0) {
                z10 = bVar.f49706b;
            }
            if ((i10 & 4) != 0) {
                summary = bVar.f49707c;
            }
            if ((i10 & 8) != 0) {
                z11 = bVar.f49708d;
            }
            l.g(selected, "selected");
            l.g(summary, "summary");
            return new b(selected, z10, summary, z11);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f49705a == bVar.f49705a && this.f49706b == bVar.f49706b && l.c(this.f49707c, bVar.f49707c) && this.f49708d == bVar.f49708d;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f49708d) + C.a(j.b(this.f49705a.hashCode() * 31, 31, this.f49706b), 31, this.f49707c);
        }

        public final String toString() {
            return "DownloadLocationUiState(selected=" + this.f49705a + ", hasSdCard=" + this.f49706b + ", summary=" + this.f49707c + ", isDownloadInProgressDialogShown=" + this.f49708d + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49709a;

        static {
            int[] iArr = new int[g.values().length];
            try {
                iArr[g.SDCARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f49709a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$reload$1", f = "DownloadLocationSettingsViewModel.kt", l = {108}, m = "invokeSuspend")
    public static final class d extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49710a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f49712c;

        /* JADX INFO: compiled from: MusicApp */
        @e(c = "com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$reload$1$snapshot$1", f = "DownloadLocationSettingsViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends i implements p<G, Continuation<? super b>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f49713a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DownloadLocationSettingsViewModel f49714b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DownloadLocationSettingsViewModel downloadLocationSettingsViewModel, String str, Continuation continuation) {
                super(2, continuation);
                this.f49713a = str;
                this.f49714b = downloadLocationSettingsViewModel;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f49714b, this.f49713a, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super b> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                g gVarC = J.c();
                boolean z10 = p379s8.j.g() != null;
                String strFreeSpaceSummary = this.f49713a;
                if (strFreeSpaceSummary == null) {
                    strFreeSpaceSummary = this.f49714b.freeSpaceSummary(gVarC);
                }
                return new b(gVarC, z10, strFreeSpaceSummary, false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f49712c = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DownloadLocationSettingsViewModel.this.new d(this.f49712c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object value;
            b bVarA;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49710a;
            DownloadLocationSettingsViewModel downloadLocationSettingsViewModel = DownloadLocationSettingsViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                Xj.c cVar = Y.f13596a;
                Xj.b bVar = Xj.b.f26480b;
                a aVar2 = new a(downloadLocationSettingsViewModel, this.f49712c, null);
                this.f49710a = 1;
                obj = C1699g.f(bVar, aVar2, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            b bVar2 = (b) obj;
            j0 j0Var = downloadLocationSettingsViewModel._state;
            do {
                value = j0Var.getValue();
                b bVar3 = (b) value;
                if (bVar3 != null) {
                    bVarA = b.a(bVar3, bVar2.f49705a, bVar2.f49706b, bVar2.f49707c, false, 8);
                } else {
                    bVarA = bVar2;
                }
            } while (!j0Var.compareAndSet(value, bVarA));
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadLocationSettingsViewModel(Application application) {
        super(application);
        l.g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).e();
        y0 y0VarA = z0.a(null);
        this._state = y0VarA;
        this.state = Q0.f(y0VarA);
        p248lh.b.b().j(0, this, false);
        reload$default(this, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String freeSpaceSummary(g location) {
        long freeSpace;
        if (location == g.SDCARD) {
            try {
                s8.j.a aVarE = p379s8.j.e();
                freeSpace = aVarE != null ? aVarE.getFreeSpace() : 0L;
            } catch (Exception unused) {
            }
        } else {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            freeSpace = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
        }
        Objects.toString(location);
        Context applicationContext = getApplication().getApplicationContext();
        p379s8.j jVar = p379s8.j.f75496a;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        String fileSize = Formatter.formatFileSize(AppleMusicApplication.a.a(), freeSpace);
        l.f(fileSize, "formatFileSize(...)");
        String string = applicationContext.getString(R.string.storage_space_available, fileSize);
        l.f(string, "getString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$3$lambda$2(DownloadLocationSettingsViewModel downloadLocationSettingsViewModel, g gVar) {
        downloadLocationSettingsViewModel.onLocationSelected(gVar);
        return Unit.f62964a;
    }

    private final void onLocationSelected(g location) {
        b value;
        b bVar;
        b value2 = this._state.getValue();
        if (value2 == null || location == value2.f49705a || MediaTransferService.f49220f == MediaTransferService.b.ONGOING) {
            return;
        }
        if (!com.apple.android.music.download.controller.a.l()) {
            startTransferService(location);
            return;
        }
        j0<b> j0Var = this._state;
        do {
            value = j0Var.getValue();
            bVar = value;
        } while (!j0Var.compareAndSet(value, bVar != null ? b.a(bVar, null, false, null, true, 7) : null));
    }

    private final void reload(String summaryOverride) {
        InterfaceC1721r0 interfaceC1721r0 = this.reloadJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        this.reloadJob = C1699g.c(c0.a(this), null, null, new d(summaryOverride, null), 3);
    }

    public static /* synthetic */ void reload$default(DownloadLocationSettingsViewModel downloadLocationSettingsViewModel, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        downloadLocationSettingsViewModel.reload(str);
    }

    private final void startTransferService(g destination) {
        Context applicationContext = getApplication().getApplicationContext();
        Intent intent = new Intent(applicationContext, (Class<?>) MediaTransferService.class);
        intent.putExtra("media_transfer_event", "value_start_transfer");
        intent.putExtra("destinationLocation", destination.name());
        try {
            applicationContext.startService(intent);
        } catch (IllegalStateException unused) {
        }
    }

    public final List<com.apple.android.music.settings2.model.b> getPreferenceItems(b currentState) {
        com.apple.android.music.settings2.model.b.AbstractC0601b.g gVar;
        Object objA;
        l.g(currentState, "currentState");
        Resources resources = getApplication().getApplicationContext().getResources();
        String[] stringArray = resources.getStringArray(R.array.download_locations);
        l.f(stringArray, "getStringArray(...)");
        String[] stringArray2 = resources.getStringArray(R.array.download_locations_values);
        l.f(stringArray2, "getStringArray(...)");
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
                l.d(str);
                objA = g.valueOf(str);
            } catch (Throwable th2) {
                objA = r.a(th2);
            }
            if (!(objA instanceof q.a)) {
                obj = objA;
            }
            arrayList.add((g) obj);
            i10++;
        }
        ArrayList arrayList2 = new ArrayList();
        int i11 = 0;
        for (Object obj2 : arrayList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                o.z();
                throw null;
            }
            g gVar2 = (g) obj2;
            if (gVar2 == null) {
                gVar = null;
            } else {
                String strName = (String) n.W(i11, stringArray);
                if (strName == null) {
                    strName = gVar2.name();
                }
                gVar = new com.apple.android.music.settings2.model.b.AbstractC0601b.g(strName, gVar2 == currentState.f49705a, null, currentState.f49706b, false, new C2143q(this, 0, gVar2), 20);
            }
            if (gVar != null) {
                arrayList2.add(gVar);
            }
            i11 = i12;
        }
        return Bd.c.l(new com.apple.android.music.settings2.model.b.a(null, arrayList2, currentState.f49707c, 51));
    }

    public final E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final x0<b> getState() {
        return this.state;
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        p248lh.b.b().l(this);
        super.onCleared();
    }

    public final void onDownloadInProgressDialogDismissed() {
        b value;
        b bVar;
        j0<b> j0Var = this._state;
        do {
            value = j0Var.getValue();
            bVar = value;
        } while (!j0Var.compareAndSet(value, bVar != null ? b.a(bVar, null, false, null, false, 7) : null));
    }

    public final void onEventMainThread(MediaTransferProgressEvent event) {
        b value;
        b bVar;
        l.g(event, "event");
        g gVar = event.f49121b;
        String string = getApplication().getApplicationContext().getString((gVar == null ? -1 : c.f49709a[gVar.ordinal()]) == 1 ? R.string.mediatransfer_transfer_progress_to_sdcard : R.string.mediatransfer_transfer_progress_to_device_storage, Integer.valueOf(event.f49120a), Integer.valueOf(event.f49122c));
        l.f(string, "getString(...)");
        j0<b> j0Var = this._state;
        do {
            value = j0Var.getValue();
            bVar = value;
        } while (!j0Var.compareAndSet(value, bVar != null ? b.a(bVar, null, false, string, false, 11) : null));
    }

    public final void onEventMainThread(ExternalSDCardUnmountedEvent event) {
        l.g(event, "event");
        reload$default(this, null, 1, null);
    }

    public final void onEventMainThread(ExternalSDCardMountedEvent event) {
        l.g(event, "event");
        reload$default(this, null, 1, null);
    }

    public final void onEventMainThread(MediaTransferStatusEvent event) {
        l.g(event, "event");
        reload(getApplication().getApplicationContext().getString(event.f49124b.e()));
    }
}
