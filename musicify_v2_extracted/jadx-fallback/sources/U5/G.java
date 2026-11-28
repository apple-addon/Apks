package U5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22091b;

    public /* synthetic */ G(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f22090a = r2
            r0.f22091b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r11) {
            r10 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            java.lang.Object r3 = r10.f22091b
            int r10 = r10.f22090a
            switch(r10) {
                case 0: goto L1fd;
                case 1: goto L1b8;
                case 2: goto L1a5;
                case 3: goto L190;
                case 4: goto L187;
                case 5: goto L16e;
                case 6: goto L139;
                case 7: goto L9a;
                case 8: goto L90;
                case 9: goto L4b;
                case 10: goto L3a;
                case 11: goto L14;
                default: goto La;
            }
        La:
            m1.y0$a r11 = (m1.y0.a) r11
            m1.y0 r3 = (p252m1.y0) r3
            m1.y0.a.i(r11, r3, r2, r2)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L14:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r10 = r11.booleanValue()
            o0.q r3 = (p290o0.q) r3
            o0.q$a r11 = r3.f66439b0
            if (r11 != 0) goto L22
            r0 = r2
            goto L35
        L22:
            r11.f66442c = r10
            o1.E r10 = p291o1.C5571k.g(r3)
            r10.Q()
            o1.E r10 = p291o1.C5571k.g(r3)
            r10.P()
            p291o1.C5583s.a(r3)
        L35:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r0)
            return r10
        L3a:
            com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11
            java.lang.String r10 = "entity"
            kotlin.jvm.internal.l.g(r11, r10)
            la.d r3 = (p242la.C5328d) r3
            K.F r10 = r3.f63902k
            r10.invoke(r11)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L4b:
            R0.d r11 = (R0.d) r11
            android.view.DragEvent r10 = r11.f16291a
            android.content.ClipDescription r10 = r10.getClipDescription()
            Yb.a r3 = (Yb.a) r3
            java.lang.Object r11 = r3.invoke()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            boolean r1 = r11 instanceof java.util.Collection
            if (r1 == 0) goto L69
            r1 = r11
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L69
            goto L8a
        L69:
            java.util.Iterator r11 = r11.iterator()
        L6d:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L8a
            java.lang.Object r1 = r11.next()
            L.a r1 = (L.a) r1
            L.a r3 = L.a.f11308c
            boolean r3 = kotlin.jvm.internal.l.c(r1, r3)
            if (r3 != 0) goto L8b
            java.lang.String r1 = r1.f11309a
            boolean r1 = r10.hasMimeType(r1)
            if (r1 == 0) goto L6d
            goto L8b
        L8a:
            r0 = r2
        L8b:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r0)
            return r10
        L90:
            m1.A r11 = (p252m1.A) r11
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            r3.setValue(r11)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L9a:
            kotlin.Pair r11 = (kotlin.Pair) r11
            int r10 = com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity.f49111U0
            java.util.Objects.toString(r11)
            java.lang.Object r10 = r11.component1()
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            r4 = r3
            com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity r4 = (com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity) r4
            r3 = 2
            if (r10 == r3) goto L12f
            r3 = 3
            if (r10 == r3) goto L119
            switch(r10) {
                case 103: goto L115;
                case 104: goto L111;
                case 105: goto Lbc;
                default: goto Lb7;
            }
        Lb7:
            r11.toString()
            goto L136
        Lbc:
            r4.o0(r2)
            java.lang.Object r10 = r11.getSecond()
            android.os.Bundle r10 = (android.os.Bundle) r10
            java.util.Objects.toString(r10)
            if (r10 == 0) goto L136
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>(r0)
            com.apple.android.music.commerce.fragments.b$d r0 = new com.apple.android.music.commerce.fragments.b$d
            r2 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r2 = r4.getString(r2)
            r0.<init>(r2, r1)
            r11.add(r0)
            java.lang.String r0 = "dialog_title"
            java.lang.String r0 = r10.getString(r0)
            com.apple.android.music.commerce.fragments.b$c r1 = new com.apple.android.music.commerce.fragments.b$c
            r1.<init>()
            if (r0 != 0) goto Lf7
            r0 = 2132018651(0x7f1405db, float:1.9675615E38)
            java.lang.String r0 = r4.getString(r0)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.l.f(r0, r2)
        Lf7:
            r1.f40223a = r0
            java.lang.String r0 = "dialog_message"
            java.lang.String r10 = r10.getString(r0)
            r1.f40224b = r10
            r1.f40225c = r11
            com.apple.android.music.commerce.fragments.b r10 = com.apple.android.music.commerce.fragments.C3368b.e1(r1)
            androidx.fragment.app.H r11 = r4.M()
            java.lang.String r0 = "b"
            r10.show(r11, r0)
            goto L136
        L111:
            r4.o0(r2)
            goto L136
        L115:
            r4.o0(r0)
            goto L136
        L119:
            com.apple.android.music.utils.J0 r10 = new com.apple.android.music.utils.J0
            r10.<init>()
            r7 = 0
            r8 = 0
            java.lang.String r5 = "student"
            java.lang.String r6 = "offers"
            r9 = 0
            android.content.Intent r10 = com.apple.android.music.utils.J0.e(r4, r5, r6, r7, r8, r9)
            r11 = 1001(0x3e9, float:1.403E-42)
            r4.s0(r10, r11)
            goto L136
        L12f:
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r10 = r4.f49112S0
            if (r10 == 0) goto L136
            r10.loadSubscriptionData()
        L136:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L139:
            java.lang.Integer r11 = (java.lang.Integer) r11
            com.apple.android.music.profiles.GenericProfileFragment r3 = (com.apple.android.music.profiles.GenericProfileFragment) r3
            android.view.View r10 = r3.f47611c
            if (r10 == 0) goto L168
            android.view.ViewGroup$LayoutParams r0 = r10.getLayoutParams()
            if (r0 == 0) goto L160
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            android.content.Context r1 = r3.getContext()
            if (r1 == 0) goto L15a
            int r11 = r11.intValue()
            int r1 = com.apple.android.music.utils.f1.d(r1)
            int r1 = r1 + r11
            r0.topMargin = r1
        L15a:
            r10.setLayoutParams(r0)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L160:
            java.lang.NullPointerException r10 = new java.lang.NullPointerException
            java.lang.String r11 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            r10.<init>(r11)
            throw r10
        L168:
            java.lang.String r10 = "favoriteToolbarTooltipViewLayout"
            kotlin.jvm.internal.l.m(r10)
            throw r1
        L16e:
            V0.M r11 = (V0.M) r11
            java.lang.String r10 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r11, r10)
            I.c r3 = (I.C1231c) r3
            java.lang.Object r10 = r3.d()
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            r11.a1(r10)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L187:
            Y7.d r3 = (Y7.d) r3
            android.view.View r11 = (android.view.View) r11
            kotlin.Unit r10 = com.apple.android.music.listennow.ListenNowEpoxyController.c(r3, r11)
            return r10
        L190:
            com.apple.android.music.common.views.Y r11 = (com.apple.android.music.common.views.Y) r11
            com.apple.android.music.common.views.Q r3 = (com.apple.android.music.common.views.Q) r3
            androidx.lifecycle.d0 r10 = r3.f42451a
            java.lang.Object r10 = r10.getValue()
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r10 = (com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel) r10
            kotlin.jvm.internal.l.d(r11)
            r10.onLongPressed(r11)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L1a5:
            android.net.Uri r11 = (android.net.Uri) r11
            int r10 = com.apple.android.music.common.MainActivity.f40503n1
            if (r11 == 0) goto L1b5
            r11.toString()
            com.apple.android.music.common.MainActivity r3 = (com.apple.android.music.common.MainActivity) r3
            r10 = 8
            com.apple.android.music.navigation.deeplink.C3836e.c(r11, r3, r1, r10)
        L1b5:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L1b8:
            r4 = r11
            m1.A r4 = (p252m1.A) r4
            r0 = r3
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r0
            android.view.View r10 = r0.f38932c
            java.lang.String r11 = "collaborationToolbarTooltipViewLayout"
            if (r10 == 0) goto L1f9
            boolean r2 = r10.isLaidOut()
            if (r2 == 0) goto L1ee
            boolean r2 = r10.isLayoutRequested()
            if (r2 != 0) goto L1ee
            q8.tb r10 = r0.f38934d
            if (r10 == 0) goto L1e8
            q8.T0 r10 = r10.f73564Z
            com.google.android.material.card.MaterialCardView r10 = r10.f71144X
            android.view.View r2 = r0.f38932c
            if (r2 == 0) goto L1e4
            r5 = 4
            r6 = 0
            r3 = 0
            r1 = r10
            com.apple.android.music.common.BaseActivityFragment.configureTooltipPointer$default(r0, r1, r2, r3, r4, r5, r6)
            goto L1f6
        L1e4:
            kotlin.jvm.internal.l.m(r11)
            throw r1
        L1e8:
            java.lang.String r10 = "mBinding"
            kotlin.jvm.internal.l.m(r10)
            throw r1
        L1ee:
            com.apple.android.music.collection.mediaapi.fragment.V1 r11 = new com.apple.android.music.collection.mediaapi.fragment.V1
            r11.<init>(r0, r4)
            r10.addOnLayoutChangeListener(r11)
        L1f6:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L1f9:
            kotlin.jvm.internal.l.m(r11)
            throw r1
        L1fd:
            java.lang.String r3 = (java.lang.String) r3
            o5.a r11 = (p295o5.a) r11
            java.lang.String r10 = "_connection"
            kotlin.jvm.internal.l.g(r11, r10)
            java.lang.String r10 = "SELECT state FROM workspec WHERE id=?"
            o5.c r10 = r11.J0(r10)
            r10.J(r0, r3)     // Catch: java.lang.Throwable -> L232
            boolean r11 = r10.H0()     // Catch: java.lang.Throwable -> L232
            if (r11 == 0) goto L235
            boolean r11 = r10.N(r2)     // Catch: java.lang.Throwable -> L232
            if (r11 == 0) goto L21d
            r11 = r1
            goto L226
        L21d:
            long r2 = r10.n0(r2)     // Catch: java.lang.Throwable -> L232
            int r11 = (int) r2     // Catch: java.lang.Throwable -> L232
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch: java.lang.Throwable -> L232
        L226:
            if (r11 != 0) goto L229
            goto L235
        L229:
            int r11 = r11.intValue()     // Catch: java.lang.Throwable -> L232
            M5.C$b r1 = U5.X.f(r11)     // Catch: java.lang.Throwable -> L232
            goto L235
        L232:
            r0 = move-exception
            r11 = r0
            goto L239
        L235:
            r10.close()
            return r1
        L239:
            r10.close()
            throw r11
    }
}
