package p033b9;

/* JADX INFO: renamed from: b9.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lb9/b;", "Lb9/Z;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC3088b extends p033b9.Z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f35476d = 0;

    public AbstractC3088b() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public void e1() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            com.apple.android.music.common.viewmodel.FamilyViewModel r3 = r2.t1()
            com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r3 = r3.getChildAccountToCreate()
            if (r3 != 0) goto L29
            com.apple.android.music.common.viewmodel.FamilyViewModel r3 = r2.t1()
            com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r0 = new com.apple.android.music.storeapi.model.responses.icloud.ChildAccount
            r0.<init>()
            android.os.Bundle r2 = r2.getArguments()
            if (r2 == 0) goto L23
            java.lang.String r1 = com.apple.android.music.utils.G.f51106c
            java.lang.String r2 = r2.getString(r1)
            goto L24
        L23:
            r2 = 0
        L24:
            r0.securityToken = r2
            r3.setChildAccountToCreate(r0)
        L29:
            return
    }

    @Override // p033b9.Z, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r3, android.os.Bundle r4) {
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onViewCreated(r3, r4)
            androidx.fragment.app.t r3 = r2.requireActivity()
            e.y r3 = r3.m0()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            K.b0 r0 = new K.b0
            r1 = 4
            r0.<init>(r2, r1)
            L0.a.f(r3, r4, r0)
            return
    }

    public final void x1() {
            r2 = this;
            com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r2.t1()
            r0.refreshFamilyMemberDetails()
            O4.w r2 = E1.M.g(r2)
            r0 = 2131362764(0x7f0a03cc, float:1.8345318E38)
            r1 = 0
            r2.g(r0, r1)
            return
    }

    public final com.apple.android.music.storeapi.model.responses.icloud.ChildAccount y1() {
            r0 = this;
            com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.t1()
            com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r0 = r0.getChildAccountToCreate()
            return r0
    }
}
