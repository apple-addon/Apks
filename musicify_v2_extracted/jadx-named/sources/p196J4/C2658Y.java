package p196J4;

import android.os.Bundle;
import androidx.fragment.app.AbstractC9015d0;
import androidx.fragment.app.InterfaceC8995M;
import com.apple.android.music.R;
import com.apple.android.music.common.C11557O;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.icloud2.fragment.AddNewMemberFragment;
import com.apple.android.music.library.LibraryBaseViewModel;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.utils.C15495G;
import com.apple.android.music.viewmodel.EnumC15618e;
import java.util.List;
import java.util.TreeMap;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0876h;
import p089E1.C0953M;
import p262M9.C3671p;
import p324P9.C4589a;
import p324P9.C4594f;
import p424U5.C6644e;
import p458W0.C7381p;
import p458W0.InterfaceC7374i;
import p465W7.C7422d;
import p712ja.C19403T0;
import p753lh.C20390b;
import p843r2.C22902c;
import p843r2.C22903d;
import p872t.InterfaceC23243a;
import p987z3.C25704E;
import p987z3.InterfaceC25705F;
import pg.C21660v;
import pg.InterfaceC21642d;

/* JADX INFO: renamed from: J4.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2658Y implements C0549w.a, InterfaceC23243a, InterfaceC7374i, C22903d.a, InterfaceC8995M, InterfaceC0876h, InterfaceC0873e, InterfaceC21642d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8439a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8440b;

    public /* synthetic */ C2658Y(Object obj, int i10) {
        this.f8439a = i10;
        this.f8440b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        switch (this.f8439a) {
            case 7:
                SocialProfileStatus socialProfileStatus = (SocialProfileStatus) obj;
                C20390b c20390bM26863b = C20390b.m26863b();
                C7422d.c cVar = C7422d.c.PROFILE_BLOCK;
                BaseContentItem baseContentItem = (BaseContentItem) this.f8440b;
                c20390bM26863b.m26867f(new SnackBarEvent(cVar, baseContentItem.getTitle().trim()));
                if (socialProfileStatus != SocialProfileStatus.PROFILE_NONE) {
                    baseContentItem.setSocialProfileFollowStatus(socialProfileStatus);
                }
                C19403T0.m25717e().m25683h(C19403T0.f62145m, Boolean.TRUE);
                C4594f.m6896a(new C4589a(EnumC15618e.SOCIAL_PROFILE_BLOCK_STATUS_CHANGED));
                break;
            default:
                ((LibraryBaseViewModel) this.f8440b).lambda$resetAndInitializeLibrary$3((Throwable) obj);
                break;
        }
    }

    @Override // p872t.InterfaceC23243a, p413Tf.InterfaceC6463e
    public Object apply(Object obj) {
        List it = (List) obj;
        C6644e c6644e = (C6644e) this.f8440b;
        C19981l.m26524f(it, "it");
        return (List) c6644e.invoke(it);
    }

    @Override // androidx.fragment.app.InterfaceC8995M
    /* JADX INFO: renamed from: b */
    public void mo831b(String str, Bundle bundle) {
        int i10 = AddNewMemberFragment.f44502g;
        C19981l.m26525g(str, "<unused var>");
        String str2 = C15495G.f52484c;
        String string = bundle.getString(str2);
        if (string == null) {
            return;
        }
        C3671p.m5699p(C0953M.m1666g((AddNewMemberFragment) this.f8440b), R.id.family_child_account_start_fragment, C22902c.m29230a(new Pair(str2, string)), null, null, 12);
    }

    @Override // pg.InterfaceC21642d
    /* JADX INFO: renamed from: c */
    public Object mo135c(C21660v c21660v) {
        return this.f8440b;
    }

    @Override // p458W0.InterfaceC7374i
    /* JADX INFO: renamed from: h */
    public double mo8h(double d10) {
        C7381p c7381p = (C7381p) this.f8440b;
        double d11 = c7381p.f25046b;
        double d12 = c7381p.f25049e;
        double d13 = c7381p.f25048d;
        return d10 >= d12 * d13 ? (Math.pow(d10 - c7381p.f25050f, 1.0d / c7381p.f25045a) - c7381p.f25047c) / d11 : (d10 - c7381p.f25051g) / d13;
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        InterfaceC25705F.c cVar = (InterfaceC25705F.c) obj;
        switch (this.f8439a) {
            case 0:
                cVar.onPlaybackParametersChanged((C25704E) this.f8440b);
                break;
            default:
                cVar.onTrackSelectionParametersChanged(((C2745m4) this.f8440b).f8898G);
                break;
        }
    }

    @Override // p843r2.C22903d.a
    public void onCancel() {
        AbstractC9015d0.b this$0 = (AbstractC9015d0.b) this.f8440b;
        C19981l.m26525g(this$0, "this$0");
        this$0.m12319a();
    }

    @Override // p083Dh.InterfaceC0876h
    public boolean test(Object obj) {
        C11557O c11557o = (C11557O) obj;
        ((EnumC11551N) this.f8440b).getClass();
        c11557o.f41787e.size();
        TreeMap treeMap = c11557o.f41788f;
        treeMap.size();
        return c11557o.f41787e.size() > treeMap.size();
    }
}
