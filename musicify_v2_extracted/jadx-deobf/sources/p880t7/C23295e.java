package p880t7;

import com.apple.android.music.collection.mediaapi.fragment.C11010o1;
import p048C4.C0558f;
import p388Sa.C5810o;
import p388Sa.C5811p;
import p388Sa.C5813r;
import p389Sb.C5897K4;
import p418U.C6509L;
import p984z0.C25538M;

/* JADX INFO: renamed from: t7.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23295e {

    /* JADX INFO: renamed from: a */
    public final C5810o f77861a = new C5810o(this, 11);

    /* JADX INFO: renamed from: b */
    public final C5811p f77862b = new C5811p(this, 10);

    /* JADX INFO: renamed from: c */
    public final C25538M f77863c;

    /* JADX INFO: renamed from: d */
    public final C25538M f77864d;

    /* JADX INFO: renamed from: e */
    public final C25538M f77865e;

    /* JADX INFO: renamed from: f */
    public final EnumC23291a f77866f;

    public C23295e(C6509L c6509l, boolean z10) {
        this.f77863c = C0558f.m1091f(new C5897K4(z10, this));
        this.f77864d = C0558f.m1091f(new C5813r(c6509l, 9));
        this.f77865e = C0558f.m1091f(new C11010o1(c6509l, 1, this));
        this.f77866f = z10 ? EnumC23291a.Uber : EnumC23291a.Standard;
    }

    /* JADX INFO: renamed from: a */
    public final float m29605a() {
        return ((Number) this.f77864d.getValue()).floatValue();
    }
}
