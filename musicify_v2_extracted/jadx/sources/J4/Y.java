package J4;

import C3.C1004w;
import U5.C2431e;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.icloud2.fragment.AddNewMemberFragment;
import com.apple.android.music.library.LibraryBaseViewModel;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.SocialProfileStatus;
import java.util.List;
import java.util.TreeMap;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Y implements C1004w.a, p389t.a, W0.i, r2.d.a, androidx.fragment.app.M, Dh.h, Dh.e, p326pg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8347b;

    public /* synthetic */ Y(Object obj, int i10) {
        this.f8346a = i10;
        this.f8347b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        switch (this.f8346a) {
            case 7:
                SocialProfileStatus socialProfileStatus = (SocialProfileStatus) obj;
                p248lh.b bVarB = p248lh.b.b();
                W7.d.c cVar = W7.d.c.PROFILE_BLOCK;
                BaseContentItem baseContentItem = (BaseContentItem) this.f8347b;
                bVarB.f(new SnackBarEvent(cVar, baseContentItem.getTitle().trim()));
                if (socialProfileStatus != SocialProfileStatus.PROFILE_NONE) {
                    baseContentItem.setSocialProfileFollowStatus(socialProfileStatus);
                }
                p202ja.T0.e().h(p202ja.T0.f60569m, Boolean.TRUE);
                P9.f.a(new P9.a(com.apple.android.music.viewmodel.e.SOCIAL_PROFILE_BLOCK_STATUS_CHANGED));
                break;
            default:
                ((LibraryBaseViewModel) this.f8347b).lambda$resetAndInitializeLibrary$3((Throwable) obj);
                break;
        }
    }

    @Override // p389t.a, Tf.e
    public Object apply(Object obj) {
        List it = (List) obj;
        C2431e c2431e = (C2431e) this.f8347b;
        kotlin.jvm.internal.l.f(it, "it");
        return (List) c2431e.invoke(it);
    }

    @Override // androidx.fragment.app.M
    public void b(String str, Bundle bundle) {
        int i10 = AddNewMemberFragment.f43284g;
        kotlin.jvm.internal.l.g(str, "<unused var>");
        String str2 = com.apple.android.music.utils.G.f51106c;
        String string = bundle.getString(str2);
        if (string == null) {
            return;
        }
        M9.p.p(E1.M.g((AddNewMemberFragment) this.f8347b), R.id.family_child_account_start_fragment, p352r2.c.a(new Pair(str2, string)), null, null, 12);
    }

    @Override // p326pg.d
    public Object c(p326pg.v vVar) {
        return this.f8347b;
    }

    @Override // W0.i
    public double h(double d10) {
        W0.p pVar = (W0.p) this.f8347b;
        double d11 = pVar.f24721b;
        double d12 = pVar.f24724e;
        double d13 = pVar.f24723d;
        return d10 >= d12 * d13 ? (Math.pow(d10 - pVar.f24725f, 1.0d / pVar.f24720a) - pVar.f24722c) / d11 : (d10 - pVar.f24726g) / d13;
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        z3.F.c cVar = (z3.F.c) obj;
        switch (this.f8346a) {
            case 0:
                cVar.onPlaybackParametersChanged((p509z3.E) this.f8347b);
                break;
            default:
                cVar.onTrackSelectionParametersChanged(((m4) this.f8347b).f8796G);
                break;
        }
    }

    @Override // r2.d.a
    public void onCancel() {
        androidx.fragment.app.d0.b this$0 = (androidx.fragment.app.d0.b) this.f8347b;
        kotlin.jvm.internal.l.g(this$0, "this$0");
        this$0.a();
    }

    @Override // Dh.h
    public boolean test(Object obj) {
        com.apple.android.music.common.O o10 = (com.apple.android.music.common.O) obj;
        ((com.apple.android.music.common.N) this.f8347b).getClass();
        o10.f40601e.size();
        TreeMap treeMap = o10.f40602f;
        treeMap.size();
        return o10.f40601e.size() > treeMap.size();
    }
}
