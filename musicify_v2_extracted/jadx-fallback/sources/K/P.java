package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9518b;

    public /* synthetic */ P(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f9517a = r2
            r0.f9518b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r2 = r6.f9518b
            int r6 = r6.f9517a
            switch(r6) {
                case 0: goto L14d;
                case 1: goto L143;
                case 2: goto L12f;
                case 3: goto L11e;
                case 4: goto Lef;
                case 5: goto Le1;
                case 6: goto Lc8;
                case 7: goto L8d;
                case 8: goto L32;
                case 9: goto L23;
                default: goto L9;
            }
        L9:
            m1.A r7 = (p252m1.A) r7
            java.lang.String r6 = "<this>"
            kotlin.jvm.internal.l.g(r7, r6)
            long r6 = r7.a()
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r0
            int r6 = (int) r6
            z0.r0 r2 = (p506z0.InterfaceC6996r0) r2
            r2.f(r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L23:
            z0.S r7 = (p506z0.S) r7
            java.lang.String r6 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r7, r6)
            la.l1 r6 = new la.l1
            com.apple.android.music.viewmodel.FloatingElementsViewModel r2 = (com.apple.android.music.viewmodel.FloatingElementsViewModel) r2
            r6.<init>(r2)
            return r6
        L32:
            R0.d r7 = (R0.d) r7
            l0.b1 r2 = (p233l0.b1) r2
            M.a r6 = M.c.a(r2)
            if (r6 == 0) goto L8a
            android.view.DragEvent r6 = r7.f16291a
            android.content.ClipData r6 = r6.getClipData()
            int r3 = r6.getItemCount()
        L46:
            if (r0 >= r3) goto L8a
            android.content.ClipData$Item r4 = r6.getItemAt(r0)
            android.net.Uri r4 = r4.getUri()
            if (r4 == 0) goto L88
            java.lang.String r4 = r4.getScheme()
            java.lang.String r5 = "content"
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L88
            O0.i$c r6 = r2.f14367a
            boolean r6 = r6.f14366H
            if (r6 == 0) goto L8a
            android.view.View r6 = p291o1.C5573l.a(r2)
            android.content.Context r6 = r6.getContext()
        L6c:
            boolean r0 = r6 instanceof android.content.ContextWrapper
            if (r0 == 0) goto L7e
            boolean r0 = r6 instanceof android.app.Activity
            if (r0 == 0) goto L77
            android.app.Activity r6 = (android.app.Activity) r6
            goto L7f
        L77:
            android.content.ContextWrapper r6 = (android.content.ContextWrapper) r6
            android.content.Context r6 = r6.getBaseContext()
            goto L6c
        L7e:
            r6 = 0
        L7f:
            if (r6 != 0) goto L82
            goto L8a
        L82:
            android.view.DragEvent r7 = r7.f16291a
            r6.requestDragAndDropPermissions(r7)
            goto L8a
        L88:
            int r0 = r0 + r1
            goto L46
        L8a:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L8d:
            Ba.l0 r7 = (Ba.l0) r7
            com.apple.android.music.search.d r6 = com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment.l
            q8.lc r2 = (p338q8.AbstractC5997lc) r2
            android.widget.RelativeLayout r6 = r2.f72910b0
            android.graphics.BlendMode r0 = android.graphics.BlendMode.SRC_OVER
            r6.setBackgroundTintBlendMode(r0)
            android.view.View r6 = r2.f30564d
            android.content.Context r6 = r6.getContext()
            r0 = 2131099680(0x7f060020, float:1.781172E38)
            int r6 = r6.getColor(r0)
            android.content.res.ColorStateList r6 = android.content.res.ColorStateList.valueOf(r6)
            boolean r7 = r7.f1161a
            if (r7 == 0) goto Lb2
            float r7 = Ba.j0.f1145c
            goto Lb4
        Lb2:
            float r7 = Ba.j0.f1144b
        Lb4:
            r0 = 255(0xff, float:3.57E-43)
            float r0 = (float) r0
            float r7 = r7 * r0
            int r7 = p347qi.a.b(r7)
            android.content.res.ColorStateList r6 = r6.withAlpha(r7)
            android.widget.RelativeLayout r7 = r2.f72910b0
            r7.setBackgroundTintList(r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Lc8:
            com.apple.android.music.utils.StoreListener$a r7 = (com.apple.android.music.utils.StoreListener.a) r7
            java.lang.String r6 = "signInEvent"
            kotlin.jvm.internal.l.g(r7, r6)
            r7.toString()
            com.apple.android.music.commerce.fragments.StorePageFragment r2 = (com.apple.android.music.commerce.fragments.StorePageFragment) r2
            java.util.Objects.toString(r2)
            com.apple.android.music.utils.StoreListener$a r6 = com.apple.android.music.utils.StoreListener.a.SIGN_IN_CANCELLED
            if (r7 != r6) goto Lde
            r2.onSignInCancelled()
        Lde:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Le1:
            J9.a r7 = (J9.a) r7
            java.util.HashMap<java.lang.String, java.lang.String> r6 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            r6 = 56
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r2
            r2.notifyActivityOfEvent(r6, r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Lef:
            r9.g r7 = (p359r9.g) r7
            com.apple.android.music.mediaapi.models.Error r6 = r7.f74884a
            java.util.Objects.toString(r6)
            com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment) r2
            com.apple.android.music.common.views.Loader r6 = r2.f38792d
            if (r6 == 0) goto Lff
            r6.b()
        Lff:
            com.apple.android.music.mediaapi.models.Error r6 = r7.f74884a
            if (r6 == 0) goto L107
            java.util.Objects.toString(r6)
            goto L11b
        L107:
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r6 = r2.d1()
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            java.lang.String r0 = "leaveCollab"
            r7.putBoolean(r0, r1)
            r6.setResultBundle(r7)
            com.apple.android.music.utils.ExtensionsKt.w(r2)
        L11b:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L11e:
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r6 = "it"
            kotlin.jvm.internal.l.g(r7, r6)
            int r6 = com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment.f43428e
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            r2.setValue(r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L12f:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            int r7 = com.apple.android.music.icloud2.fragment.AddNewMemberFragment.f43284g
            com.apple.android.music.icloud2.fragment.AddNewMemberFragment r2 = (com.apple.android.music.icloud2.fragment.AddNewMemberFragment) r2
            com.apple.android.music.icloud2.model.AddNewMemberViewModel r7 = r2.A1()
            r7.setContactsPermission(r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L143:
            i1.x r7 = (p173i1.x) r7
            oi.a r2 = (p308oi.a) r2
            r2.invoke()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L14d:
            o1.L0 r7 = (p291o1.L0) r7
            kotlin.jvm.internal.B r2 = (kotlin.jvm.internal.B) r2
            boolean r6 = r2.f62965a
            if (r6 != 0) goto L160
            java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableContainerNode"
            kotlin.jvm.internal.l.e(r7, r6)
            O.P0 r7 = (O.P0) r7
            boolean r6 = r7.f13833M
            if (r6 == 0) goto L161
        L160:
            r0 = r1
        L161:
            r2.f62965a = r0
            r6 = r0 ^ 1
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
    }
}
