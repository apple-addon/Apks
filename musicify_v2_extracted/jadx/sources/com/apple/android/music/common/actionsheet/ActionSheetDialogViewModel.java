package com.apple.android.music.common.actionsheet;

import Nj.C1699g;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import androidx.lifecycle.AndroidViewModel;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J=\u0010\u001d\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001f\u0010\u000fR$\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/model/BaseContentItem;", LookupType.ITEM, "", "isItemAllowedInML", "(Lcom/apple/android/music/model/BaseContentItem;)Z", "Lcom/apple/android/music/common/activity/BaseActivity;", "activity", "", "showMaxPinItemsReachedDialog", "(Lcom/apple/android/music/common/activity/BaseActivity;)V", "showAutomaticallyDownloadLibraryPinsConfirmDialog", "Landroid/content/Context;", "context", "Ljava/util/Locale;", "desiredLocale", "Landroid/content/res/Resources;", "getLocalizedResources", "(Landroid/content/Context;Ljava/util/Locale;)Landroid/content/res/Resources;", "", "defaultPinAction", "pinOperation", "LF9/o$b;", "callback", "setPinLibraryItemStatus", "(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;IILF9/o$b;)V", "showDownloadLibraryPinDialog", "Lcom/apple/android/music/common/actionsheet/t;", "dataSource", "Lcom/apple/android/music/common/actionsheet/t;", "getDataSource", "()Lcom/apple/android/music/common/actionsheet/t;", "setDataSource", "(Lcom/apple/android/music/common/actionsheet/t;)V", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActionSheetDialogViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final int SHOW_DOWNLOAD_PINNED_ITEMS_DIALOG_AT_SECOND_ITEM = 2;
    private static final String TAG = "ActionSheetDialogViewModel";
    private C3428t dataSource;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = ActionSheetDialogViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$setPinLibraryItemStatus$2", f = "ActionSheetDialogViewModel.kt", l = {87, 103}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public MediaLibrary f40759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f40760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f40761c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f40762d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ActionSheetDialogViewModel f40763e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ BaseActivity f40764f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ BaseContentItem f40765g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ int f40766h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ F9.o.b f40767j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i10, ActionSheetDialogViewModel actionSheetDialogViewModel, BaseActivity baseActivity, BaseContentItem baseContentItem, int i11, F9.o.b bVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f40762d = i10;
            this.f40763e = actionSheetDialogViewModel;
            this.f40764f = baseActivity;
            this.f40765g = baseContentItem;
            this.f40766h = i11;
            this.f40767j = bVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f40762d, this.f40763e, this.f40764f, this.f40765g, this.f40766h, this.f40767j, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00d4  */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00f3, code lost:
        
            if (r13 == r0) goto L34;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 360
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = ActionSheetDialogViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$showDownloadLibraryPinDialog$2", f = "ActionSheetDialogViewModel.kt", l = {BR.forceLyricsButtonEnabled, BR.genre}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40768a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ BaseActivity f40770c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(BaseActivity baseActivity, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f40770c = baseActivity;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ActionSheetDialogViewModel.this.new e(this.f40770c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0055, code lost:
        
            if (r5 == r0) goto L23;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) throws java.lang.Exception {
            /*
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f40768a
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L1c
                if (r1 == r2) goto L18
                if (r1 != r3) goto L10
                p020ai.r.b(r5)
                goto L58
            L10:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L18:
                p020ai.r.b(r5)
                goto L35
            L1c:
                p020ai.r.b(r5)
                ja.Y r5 = p202ja.Y.f60604a
                r4.f40768a = r2
                r5.getClass()
                ja.E0 r5 = p202ja.Y.j()
                java.lang.Boolean r1 = java.lang.Boolean.FALSE
                O2.e$a<java.lang.Boolean> r2 = p202ja.Y.f60605b
                java.lang.Object r5 = r5.e(r2, r1, r4)
                if (r5 != r0) goto L35
                goto L57
            L35:
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                if (r5 == 0) goto L40
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            L40:
                com.apple.android.medialibrary.library.MediaLibrary r5 = com.apple.android.medialibrary.library.a.d0()
                if (r5 == 0) goto L4e
                r1 = 0
                com.apple.android.medialibrary.library.a r5 = (com.apple.android.medialibrary.library.a) r5
                zh.m r5 = r5.l0(r1)
                goto L4f
            L4e:
                r5 = 0
            L4f:
                r4.f40768a = r3
                java.lang.Object r5 = com.apple.android.music.utils.P0.a(r5, r4)
                if (r5 != r0) goto L58
            L57:
                return r0
            L58:
                com.apple.android.medialibrary.results.l r5 = (com.apple.android.medialibrary.results.l) r5
                int r5 = r5.getItemCount()
                if (r5 != r3) goto L67
                com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r5 = com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel.this
                com.apple.android.music.common.activity.BaseActivity r4 = r4.f40770c
                com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel.access$showAutomaticallyDownloadLibraryPinsConfirmDialog(r5, r4)
            L67:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionSheetDialogViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
    }

    private final Resources getLocalizedResources(Context context, Locale desiredLocale) {
        Configuration configuration = context.getResources().getConfiguration();
        kotlin.jvm.internal.l.f(configuration, "getConfiguration(...)");
        Configuration configuration2 = new Configuration(configuration);
        configuration2.setLocale(desiredLocale);
        Resources resources = context.createConfigurationContext(configuration2).getResources();
        kotlin.jvm.internal.l.f(resources, "getResources(...)");
        return resources;
    }

    private final boolean isItemAllowedInML(BaseContentItem item) {
        if (item == null || !A.b.g()) {
            return false;
        }
        Qb.a.f15781a.getClass();
        return Qb.a.h() && F9.o.r(item.getContentType());
    }

    public static /* synthetic */ void setPinLibraryItemStatus$default(ActionSheetDialogViewModel actionSheetDialogViewModel, BaseActivity baseActivity, BaseContentItem baseContentItem, int i10, int i11, F9.o.b bVar, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            bVar = null;
        }
        actionSheetDialogViewModel.setPinLibraryItemStatus(baseActivity, baseContentItem, i10, i11, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showAutomaticallyDownloadLibraryPinsConfirmDialog(final BaseActivity activity) {
        ArrayList<C3368b.d> arrayList = new ArrayList<>(2);
        C3368b.e eVar = C3368b.e.HORIZONTAL;
        String string = activity != null ? activity.getString(R.string.library_pin_download_pins_dialog_title) : null;
        String string2 = activity != null ? activity.getString(R.string.library_pin_download_pins_dialog_msg) : null;
        arrayList.add(new C3368b.d(activity != null ? activity.getString(R.string.not_now) : null, new View.OnClickListener(this) { // from class: com.apple.android.music.common.actionsheet.y

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ActionSheetDialogViewModel f41138b;

            {
                this.f41138b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActionSheetDialogViewModel.showAutomaticallyDownloadLibraryPinsConfirmDialog$lambda$5(activity, this.f41138b, view);
            }
        }));
        arrayList.add(new C3368b.d(activity != null ? activity.getString(R.string.button_turn_on) : null, new ViewOnClickListenerC3434z(activity, this, 0)));
        if (activity != null) {
            C3368b.c cVar = new C3368b.c();
            cVar.f40223a = string;
            cVar.f40224b = string2;
            cVar.f40225c = arrayList;
            cVar.f40226d = true;
            if (eVar != null) {
                cVar.f40228f = eVar;
            }
            activity.l0(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAutomaticallyDownloadLibraryPinsConfirmDialog$lambda$5(BaseActivity baseActivity, ActionSheetDialogViewModel actionSheetDialogViewModel, View view) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        L6.a.d(AppleMusicApplication.a.a()).c(false);
        p202ja.Y.f60604a.getClass();
        p202ja.Y.j().h(p202ja.Y.f60605b, Boolean.TRUE);
        if (baseActivity != null) {
            HashMap map = new HashMap();
            ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
            map.put("actionType", clickActionType.getActionName());
            map.put("targetId", "NotNow");
            Locale US = Locale.US;
            kotlin.jvm.internal.l.f(US, "US");
            Resources localizedResources = actionSheetDialogViewModel.getLocalizedResources(baseActivity, US);
            String string = localizedResources.getString(R.string.library_pin_download_pins_dialog_title);
            kotlin.jvm.internal.l.f(string, "getString(...)");
            String strB = Gj.w.B(string, " ", "");
            String string2 = localizedResources.getString(R.string.library_pin_download_pins_dialog_msg);
            kotlin.jvm.internal.l.f(string2, "getString(...)");
            com.apple.android.music.metrics.b.y(baseActivity, ClickEvent.ClickDialogId.DOWNLOAD_PINS.getId(), ClickEvent.ClickDialogType.OK_CANCEL.getDialogType(), strB, string2, new String[]{"Turn On", "Not Now"}, "NotNow", ClickEvent.ClickTargetType.button.getTargetName(), clickActionType.getActionName(), map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAutomaticallyDownloadLibraryPinsConfirmDialog$lambda$7(BaseActivity baseActivity, ActionSheetDialogViewModel actionSheetDialogViewModel, View view) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        L6.a.d(AppleMusicApplication.a.a()).c(true);
        p202ja.Y.f60604a.getClass();
        p202ja.Y.j().h(p202ja.Y.f60605b, Boolean.TRUE);
        if (baseActivity != null) {
            HashMap map = new HashMap();
            ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
            map.put("actionType", clickActionType.getActionName());
            map.put("targetId", "TurnOn");
            Locale US = Locale.US;
            kotlin.jvm.internal.l.f(US, "US");
            Resources localizedResources = actionSheetDialogViewModel.getLocalizedResources(baseActivity, US);
            String string = localizedResources.getString(R.string.library_pin_download_pins_dialog_title);
            kotlin.jvm.internal.l.f(string, "getString(...)");
            String strB = Gj.w.B(string, " ", "");
            String string2 = localizedResources.getString(R.string.library_pin_download_pins_dialog_msg);
            kotlin.jvm.internal.l.f(string2, "getString(...)");
            com.apple.android.music.metrics.b.y(baseActivity, ClickEvent.ClickDialogId.DOWNLOAD_PINS.getId(), ClickEvent.ClickDialogType.OK_CANCEL.getDialogType(), strB, string2, new String[]{"Turn On", "Not Now"}, "TurnOn", ClickEvent.ClickTargetType.button.getTargetName(), clickActionType.getActionName(), map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showMaxPinItemsReachedDialog(final BaseActivity activity) {
        if (activity != null) {
            ArrayList<C3368b.d> arrayList = new ArrayList<>(2);
            C3368b.c cVarD = I6.P.d(arrayList, new C3368b.d(activity.getString(R.string.ok), new View.OnClickListener() { // from class: com.apple.android.music.common.actionsheet.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ActionSheetDialogViewModel.showMaxPinItemsReachedDialog$lambda$3$lambda$2(this.f41134a, activity, activity, view);
                }
            }));
            cVarD.f40223a = activity.getString(R.string.library_pins_reached_maximum_allowed_dialog_title);
            cVarD.f40224b = activity.getString(R.string.library_pins_reached_maximum_allowed_dialog_msg);
            cVarD.f40225c = arrayList;
            activity.l0(cVarD);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMaxPinItemsReachedDialog$lambda$3$lambda$2(ActionSheetDialogViewModel actionSheetDialogViewModel, BaseActivity baseActivity, BaseActivity baseActivity2, View view) {
        HashMap map = new HashMap();
        ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
        map.put("actionType", clickActionType.getActionName());
        map.put("targetId", "OK");
        Locale US = Locale.US;
        kotlin.jvm.internal.l.f(US, "US");
        Resources localizedResources = actionSheetDialogViewModel.getLocalizedResources(baseActivity, US);
        String string = localizedResources.getString(R.string.library_pins_reached_maximum_allowed_dialog_title);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        String strB = Gj.w.B(string, " ", "");
        String string2 = localizedResources.getString(R.string.library_pins_reached_maximum_allowed_dialog_msg);
        kotlin.jvm.internal.l.f(string2, "getString(...)");
        com.apple.android.music.metrics.b.y(baseActivity2, ClickEvent.ClickDialogId.PINNED_CONTENT.getId(), ClickEvent.ClickDialogType.OK.getDialogType(), strB, string2, new String[]{"OK"}, "OK", ClickEvent.ClickTargetType.button.getTargetName(), clickActionType.getActionName(), map);
    }

    public final C3428t getDataSource() {
        return this.dataSource;
    }

    public final void setDataSource(C3428t c3428t) {
        this.dataSource = c3428t;
    }

    public final void setPinLibraryItemStatus(BaseActivity activity, BaseContentItem item, int defaultPinAction, int pinOperation, F9.o.b callback) {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady() || item == null || !isItemAllowedInML(item)) {
            return;
        }
        C1699g.c(androidx.lifecycle.c0.a(this), new b(Nj.D.a.f13561a), null, new c(pinOperation, this, activity, item, defaultPinAction, callback, null), 2);
    }

    public final void showDownloadLibraryPinDialog(BaseActivity activity) {
        if (activity != null && Nj.H.g(androidx.lifecycle.c0.a(this))) {
            p202ja.Y.f60604a.getClass();
            p202ja.Y.j().h(p202ja.Y.f60610g, Boolean.TRUE);
            C1699g.c(androidx.lifecycle.c0.a(this), new d(Nj.D.a.f13561a), null, new e(activity, null), 2);
        }
    }
}
