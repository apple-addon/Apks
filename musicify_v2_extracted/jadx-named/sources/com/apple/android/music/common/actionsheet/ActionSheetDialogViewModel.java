package com.apple.android.music.common.actionsheet;

import ai.C8541r;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10516c;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.utils.C15515P0;
import com.apple.android.music.viewmodel.EnumC15620g;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p006A6.C0076b;
import p035Bd.C0354c;
import p093E5.C1000b;
import p094E6.C1002a;
import p1000zh.AbstractC25927m;
import p115F6.AbstractC1304n;
import p115F6.C1298h;
import p118F9.C1369o;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p149Gj.C1732w;
import p177I6.C2282P;
import p239L6.SharedPreferencesOnSharedPreferenceChangeListenerC3477a;
import p259M6.C3651d;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p270Mh.C3761o;
import p292Nj.C4054H;
import p292Nj.C4060K;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p324P9.C4593e;
import p324P9.C4594f;
import p347Qb.C4777a;
import p475Wh.C7482a;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p712ja.C19412Y;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J=\u0010\u001d\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001f\u0010\u000fR$\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006)"}, m26487d2 = {"Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/model/BaseContentItem;", LookupType.ITEM, "", "isItemAllowedInML", "(Lcom/apple/android/music/model/BaseContentItem;)Z", "Lcom/apple/android/music/common/activity/BaseActivity;", "activity", "", "showMaxPinItemsReachedDialog", "(Lcom/apple/android/music/common/activity/BaseActivity;)V", "showAutomaticallyDownloadLibraryPinsConfirmDialog", "Landroid/content/Context;", "context", "Ljava/util/Locale;", "desiredLocale", "Landroid/content/res/Resources;", "getLocalizedResources", "(Landroid/content/Context;Ljava/util/Locale;)Landroid/content/res/Resources;", "", "defaultPinAction", "pinOperation", "LF9/o$b;", "callback", "setPinLibraryItemStatus", "(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;IILF9/o$b;)V", "showDownloadLibraryPinDialog", "Lcom/apple/android/music/common/actionsheet/t;", "dataSource", "Lcom/apple/android/music/common/actionsheet/t;", "getDataSource", "()Lcom/apple/android/music/common/actionsheet/t;", "setDataSource", "(Lcom/apple/android/music/common/actionsheet/t;)V", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ActionSheetDialogViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final int SHOW_DOWNLOAD_PINNED_ITEMS_DIALOG_AT_SECOND_ITEM = 2;
    private static final String TAG = "ActionSheetDialogViewModel";
    private C11722t dataSource;

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11606b extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = ActionSheetDialogViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$setPinLibraryItemStatus$2", m24904f = "ActionSheetDialogViewModel.kt", m24905l = {87, 103}, m24906m = "invokeSuspend")
    public static final class C11607c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public MediaLibrary f41949a;

        /* JADX INFO: renamed from: b */
        public long f41950b;

        /* JADX INFO: renamed from: c */
        public int f41951c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f41952d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ActionSheetDialogViewModel f41953e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ BaseActivity f41954f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ BaseContentItem f41955g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ int f41956h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C1369o.b f41957j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11607c(int i10, ActionSheetDialogViewModel actionSheetDialogViewModel, BaseActivity baseActivity, BaseContentItem baseContentItem, int i11, C1369o.b bVar, Continuation<? super C11607c> continuation) {
            super(2, continuation);
            this.f41952d = i10;
            this.f41953e = actionSheetDialogViewModel;
            this.f41954f = baseActivity;
            this.f41955g = baseContentItem;
            this.f41956h = i11;
            this.f41957j = bVar;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11607c(this.f41952d, this.f41953e, this.f41954f, this.f41955g, this.f41956h, this.f41957j, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11607c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00d4  */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00f3, code lost:
        
            if (r13 == r0) goto L34;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            MediaLibrary mediaLibraryM15114d0;
            long jCurrentTimeMillis;
            AbstractC25927m abstractC25927mM32286e;
            long j10;
            C3651d c3651dM5646a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41951c;
            int i11 = this.f41952d;
            if (i10 != 0) {
                if (i10 == 1) {
                    j10 = this.f41950b;
                    mediaLibraryM15114d0 = this.f41949a;
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                C19981l.m26524f(obj, "toSuspendable(...)");
                SVMediaError sVMediaError = ((C10516c) obj).f38411a;
                if (sVMediaError.code() == SVMediaError.EnumC10513a.NoError) {
                    String unused = ActionSheetDialogViewModel.TAG;
                    System.currentTimeMillis();
                    C1369o.b bVar = this.f41957j;
                    if (bVar != null) {
                        C11663e c11663e = ((C11667i) bVar).f42155a;
                        c11663e.f42135W.isDownloaded();
                        c11663e.f42135W.getTitle();
                        C19412Y.f62180a.getClass();
                        ((Boolean) C19412Y.m25741j().m25679d(C19412Y.f62181b, Boolean.FALSE)).getClass();
                        c11663e.f42139a0.showDownloadLibraryPinDialog(c11663e.m16067K());
                    }
                    C4594f.m6896a(new C4593e(EnumC15620g.LIBRARY_PINS_FORCE_NEW_QUERY, 0));
                } else {
                    C4060K.m6151c(Log.e(ActionSheetDialogViewModel.TAG, "SetItemPinMLAction: error " + sVMediaError.code()));
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 == null) {
                String unused2 = ActionSheetDialogViewModel.TAG;
                return Unit.f64582a;
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            if (i11 == 1) {
                C10503a c10503a = (C10503a) mediaLibraryM15114d0;
                if (c10503a.mo15094r()) {
                    int i12 = C1298h.f3941g;
                    SVMediaLibrary.SVMediaLibraryPtr library = c10503a.f38371g;
                    C19981l.m26525g(library, "library");
                    C1000b idGenerator = c10503a.f38369e;
                    C19981l.m26525g(idGenerator, "idGenerator");
                    C1298h c1298h = new C1298h(library, c10503a, ((AtomicInteger) idGenerator.f3199a).getAndIncrement());
                    ExecutorService executorService = AbstractC1304n.f3952e;
                    C4518o c4518o = C7482a.f25397a;
                    C3761o c3761oM32296l = c1298h.m32296l(new C4507d(executorService));
                    C1002a c1002a = c10503a.f38368d;
                    abstractC25927mM32286e = new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c1298h, c1002a)), new C1569h(c1298h, c1002a)), new C1571j(c1298h, c1002a));
                } else {
                    abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("pinLimitReached error, state = " + c10503a.f38372h));
                }
                this.f41949a = mediaLibraryM15114d0;
                this.f41950b = jCurrentTimeMillis;
                this.f41951c = 1;
                obj = C15515P0.m19376a(abstractC25927mM32286e, this);
                if (obj != enumC18475a) {
                    j10 = jCurrentTimeMillis;
                }
            } else {
                BaseContentItem baseContentItem = this.f41955g;
                c3651dM5646a = C3651d.m5646a(baseContentItem);
                if (c3651dM5646a != null) {
                    c3651dM5646a.m5651f(this.f41956h);
                    c3651dM5646a.m5652g(i11);
                }
                AbstractC25927m<C10516c> abstractC25927mMo15095s = mediaLibraryM15114d0.mo15095s(C0354c.m568l(c3651dM5646a), C0354c.m568l(baseContentItem));
                this.f41949a = null;
                this.f41950b = jCurrentTimeMillis;
                this.f41951c = 2;
                obj = C15515P0.m19376a(abstractC25927mMo15095s, this);
            }
            return enumC18475a;
            C19981l.m26524f(obj, "toSuspendable(...)");
            if (((Boolean) obj).booleanValue()) {
                this.f41953e.showMaxPinItemsReachedDialog(this.f41954f);
                return Unit.f64582a;
            }
            jCurrentTimeMillis = j10;
            BaseContentItem baseContentItem2 = this.f41955g;
            c3651dM5646a = C3651d.m5646a(baseContentItem2);
            if (c3651dM5646a != null) {
                c3651dM5646a.m5651f(this.f41956h);
                c3651dM5646a.m5652g(i11);
            }
            AbstractC25927m<C10516c> abstractC25927mMo15095s2 = mediaLibraryM15114d0.mo15095s(C0354c.m568l(c3651dM5646a), C0354c.m568l(baseContentItem2));
            this.f41949a = null;
            this.f41950b = jCurrentTimeMillis;
            this.f41951c = 2;
            obj = C15515P0.m19376a(abstractC25927mMo15095s2, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11608d extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = ActionSheetDialogViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$showDownloadLibraryPinDialog$2", m24904f = "ActionSheetDialogViewModel.kt", m24905l = {C13449BR.forceLyricsButtonEnabled, C13449BR.genre}, m24906m = "invokeSuspend")
    public static final class C11609e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41958a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ BaseActivity f41960c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11609e(BaseActivity baseActivity, Continuation<? super C11609e> continuation) {
            super(2, continuation);
            this.f41960c = baseActivity;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ActionSheetDialogViewModel.this.new C11609e(this.f41960c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11609e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0055, code lost:
        
            if (r5 == r0) goto L23;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41958a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C19412Y c19412y = C19412Y.f62180a;
                this.f41958a = 1;
                c19412y.getClass();
                obj = C19412Y.m25741j().m25680e(C19412Y.f62181b, Boolean.FALSE, this);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            if (((AbstractC10525l) obj).getItemCount() == 2) {
                ActionSheetDialogViewModel.this.showAutomaticallyDownloadLibraryPinsConfirmDialog(this.f41960c);
            }
            return Unit.f64582a;
            if (((Boolean) obj).booleanValue()) {
                return Unit.f64582a;
            }
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            AbstractC25927m<AbstractC10525l> abstractC25927mM15130l0 = mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).m15130l0(false) : null;
            this.f41958a = 2;
            obj = C15515P0.m19376a(abstractC25927mM15130l0, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionSheetDialogViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
    }

    private final Resources getLocalizedResources(Context context, Locale desiredLocale) {
        Configuration configuration = context.getResources().getConfiguration();
        C19981l.m26524f(configuration, "getConfiguration(...)");
        Configuration configuration2 = new Configuration(configuration);
        configuration2.setLocale(desiredLocale);
        Resources resources = context.createConfigurationContext(configuration2).getResources();
        C19981l.m26524f(resources, "getResources(...)");
        return resources;
    }

    private final boolean isItemAllowedInML(BaseContentItem item) {
        if (item == null || !C0001b.m7g()) {
            return false;
        }
        C4777a.f15977a.getClass();
        return C4777a.m7054h() && C1369o.m2321r(item.getContentType());
    }

    public static /* synthetic */ void setPinLibraryItemStatus$default(ActionSheetDialogViewModel actionSheetDialogViewModel, BaseActivity baseActivity, BaseContentItem baseContentItem, int i10, int i11, C1369o.b bVar, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            bVar = null;
        }
        actionSheetDialogViewModel.setPinLibraryItemStatus(baseActivity, baseContentItem, i10, i11, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showAutomaticallyDownloadLibraryPinsConfirmDialog(final BaseActivity activity) {
        ArrayList<C11378b.d> arrayList = new ArrayList<>(2);
        C11378b.e eVar = C11378b.e.HORIZONTAL;
        String string = activity != null ? activity.getString(R.string.library_pin_download_pins_dialog_title) : null;
        String string2 = activity != null ? activity.getString(R.string.library_pin_download_pins_dialog_msg) : null;
        arrayList.add(new C11378b.d(activity != null ? activity.getString(R.string.not_now) : null, new View.OnClickListener(this) { // from class: com.apple.android.music.common.actionsheet.y

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ActionSheetDialogViewModel f42330b;

            {
                this.f42330b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActionSheetDialogViewModel.showAutomaticallyDownloadLibraryPinsConfirmDialog$lambda$5(activity, this.f42330b, view);
            }
        }));
        arrayList.add(new C11378b.d(activity != null ? activity.getString(R.string.button_turn_on) : null, new ViewOnClickListenerC11728z(activity, this, 0)));
        if (activity != null) {
            C11378b.c cVar = new C11378b.c();
            cVar.f41406a = string;
            cVar.f41407b = string2;
            cVar.f41408c = arrayList;
            cVar.f41409d = true;
            if (eVar != null) {
                cVar.f41411f = eVar;
            }
            activity.mo15647l0(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAutomaticallyDownloadLibraryPinsConfirmDialog$lambda$5(BaseActivity baseActivity, ActionSheetDialogViewModel actionSheetDialogViewModel, View view) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        SharedPreferencesOnSharedPreferenceChangeListenerC3477a.m5401d(AppleMusicApplication.C10541a.m15193a()).m5404c(false);
        C19412Y.f62180a.getClass();
        C19412Y.m25741j().m25683h(C19412Y.f62181b, Boolean.TRUE);
        if (baseActivity != null) {
            HashMap map = new HashMap();
            ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
            map.put("actionType", clickActionType.getActionName());
            map.put("targetId", "NotNow");
            Locale US = Locale.US;
            C19981l.m26524f(US, "US");
            Resources localizedResources = actionSheetDialogViewModel.getLocalizedResources(baseActivity, US);
            String string = localizedResources.getString(R.string.library_pin_download_pins_dialog_title);
            C19981l.m26524f(string, "getString(...)");
            String strM2970B = C1732w.m2970B(string, " ", "");
            String string2 = localizedResources.getString(R.string.library_pin_download_pins_dialog_msg);
            C19981l.m26524f(string2, "getString(...)");
            EnumC13331b.m16926y(baseActivity, ClickEvent.ClickDialogId.DOWNLOAD_PINS.getId(), ClickEvent.ClickDialogType.OK_CANCEL.getDialogType(), strM2970B, string2, new String[]{"Turn On", "Not Now"}, "NotNow", ClickEvent.ClickTargetType.button.getTargetName(), clickActionType.getActionName(), map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAutomaticallyDownloadLibraryPinsConfirmDialog$lambda$7(BaseActivity baseActivity, ActionSheetDialogViewModel actionSheetDialogViewModel, View view) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        SharedPreferencesOnSharedPreferenceChangeListenerC3477a.m5401d(AppleMusicApplication.C10541a.m15193a()).m5404c(true);
        C19412Y.f62180a.getClass();
        C19412Y.m25741j().m25683h(C19412Y.f62181b, Boolean.TRUE);
        if (baseActivity != null) {
            HashMap map = new HashMap();
            ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
            map.put("actionType", clickActionType.getActionName());
            map.put("targetId", "TurnOn");
            Locale US = Locale.US;
            C19981l.m26524f(US, "US");
            Resources localizedResources = actionSheetDialogViewModel.getLocalizedResources(baseActivity, US);
            String string = localizedResources.getString(R.string.library_pin_download_pins_dialog_title);
            C19981l.m26524f(string, "getString(...)");
            String strM2970B = C1732w.m2970B(string, " ", "");
            String string2 = localizedResources.getString(R.string.library_pin_download_pins_dialog_msg);
            C19981l.m26524f(string2, "getString(...)");
            EnumC13331b.m16926y(baseActivity, ClickEvent.ClickDialogId.DOWNLOAD_PINS.getId(), ClickEvent.ClickDialogType.OK_CANCEL.getDialogType(), strM2970B, string2, new String[]{"Turn On", "Not Now"}, "TurnOn", ClickEvent.ClickTargetType.button.getTargetName(), clickActionType.getActionName(), map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showMaxPinItemsReachedDialog(final BaseActivity activity) {
        if (activity != null) {
            ArrayList<C11378b.d> arrayList = new ArrayList<>(2);
            C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(activity.getString(R.string.ok), new View.OnClickListener() { // from class: com.apple.android.music.common.actionsheet.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ActionSheetDialogViewModel.showMaxPinItemsReachedDialog$lambda$3$lambda$2(this.f42326a, activity, activity, view);
                }
            }));
            cVarM3638d.f41406a = activity.getString(R.string.library_pins_reached_maximum_allowed_dialog_title);
            cVarM3638d.f41407b = activity.getString(R.string.library_pins_reached_maximum_allowed_dialog_msg);
            cVarM3638d.f41408c = arrayList;
            activity.mo15647l0(cVarM3638d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMaxPinItemsReachedDialog$lambda$3$lambda$2(ActionSheetDialogViewModel actionSheetDialogViewModel, BaseActivity baseActivity, BaseActivity baseActivity2, View view) {
        HashMap map = new HashMap();
        ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
        map.put("actionType", clickActionType.getActionName());
        map.put("targetId", "OK");
        Locale US = Locale.US;
        C19981l.m26524f(US, "US");
        Resources localizedResources = actionSheetDialogViewModel.getLocalizedResources(baseActivity, US);
        String string = localizedResources.getString(R.string.library_pins_reached_maximum_allowed_dialog_title);
        C19981l.m26524f(string, "getString(...)");
        String strM2970B = C1732w.m2970B(string, " ", "");
        String string2 = localizedResources.getString(R.string.library_pins_reached_maximum_allowed_dialog_msg);
        C19981l.m26524f(string2, "getString(...)");
        EnumC13331b.m16926y(baseActivity2, ClickEvent.ClickDialogId.PINNED_CONTENT.getId(), ClickEvent.ClickDialogType.OK.getDialogType(), strM2970B, string2, new String[]{"OK"}, "OK", ClickEvent.ClickTargetType.button.getTargetName(), clickActionType.getActionName(), map);
    }

    public final C11722t getDataSource() {
        return this.dataSource;
    }

    public final void setDataSource(C11722t c11722t) {
        this.dataSource = c11722t;
    }

    public final void setPinLibraryItemStatus(BaseActivity activity, BaseContentItem item, int defaultPinAction, int pinOperation, C1369o.b callback) {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady() || item == null || !isItemAllowedInML(item)) {
            return;
        }
        C4101g.m6221c(C9161c0.m12808a(this), new C11606b(InterfaceC4046D.a.f13735a), null, new C11607c(pinOperation, this, activity, item, defaultPinAction, callback, null), 2);
    }

    public final void showDownloadLibraryPinDialog(BaseActivity activity) {
        if (activity != null && C4054H.m6148g(C9161c0.m12808a(this))) {
            C19412Y.f62180a.getClass();
            C19412Y.m25741j().m25683h(C19412Y.f62186g, Boolean.TRUE);
            C4101g.m6221c(C9161c0.m12808a(this), new C11608d(InterfaceC4046D.a.f13735a), null, new C11609e(activity, null), 2);
        }
    }
}
