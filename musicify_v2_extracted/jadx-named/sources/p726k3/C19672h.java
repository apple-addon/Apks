package p726k3;

import android.content.Context;
import bi.C10085x;
import com.apple.android.music.profiles.C14043E;
import java.io.File;
import p035Bd.C0354c;
import p149Gj.C1725p;
import p204Jc.C2859a;
import p215K2.C3099P;
import p215K2.C3119f;
import p215K2.C3133m;
import p236L2.C3440a;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p296O2.AbstractC4310e;
import p296O2.C4308c;
import p296O2.C4309d;
import p296O2.C4312g;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;

/* JADX INFO: renamed from: k3.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19672h implements InterfaceC19671g<AbstractC4310e> {

    /* JADX INFO: renamed from: a */
    public static final C19672h f63467a = new C19672h();

    @Override // p726k3.InterfaceC19671g
    /* JADX INFO: renamed from: a */
    public final File mo10613a(Context context, String str) {
        return C2859a.m4706d(context, str);
    }

    @Override // p726k3.InterfaceC19671g
    /* JADX INFO: renamed from: b */
    public final Object mo10614b(Context context, String str) {
        C14043E c14043e = new C14043E(context, 2, str);
        C7858c c7858c = C4087Y.f13770a;
        C6877d c6877dM6142a = C4054H.m6142a(ExecutorC7857b.f26834b.plus(C1725p.m2943c()));
        C10085x c10085x = C10085x.f36819a;
        return new C4308c(new C4308c(new C3133m(new C3099P(C4312g.f14606a, new C4309d(c14043e)), C0354c.m568l(new C3119f(c10085x, null)), new C3440a(), c6877dM6142a)));
    }
}
