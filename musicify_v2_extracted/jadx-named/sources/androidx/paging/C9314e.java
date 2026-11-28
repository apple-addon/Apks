package androidx.paging;

import com.google.android.exoplayer2.util.Log;
import kotlin.jvm.internal.C19981l;
import p020Ak.C0200r;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p334Pj.EnumC4675a;
import p355Qj.C4829D0;
import p355Qj.C4877m0;
import p355Qj.C4881o0;
import p355Qj.C4885q0;
import p355Qj.InterfaceC4864g;
import p402T4.C6311c;
import p402T4.C6313d;
import p402T4.C6315e;
import p890u3.C23408a;

/* JADX INFO: renamed from: androidx.paging.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9314e<T> {

    /* JADX INFO: renamed from: a */
    public final C9326k<T> f33207a;

    /* JADX INFO: renamed from: b */
    public final C4881o0 f33208b;

    /* JADX INFO: renamed from: c */
    public final C4829D0 f33209c;

    /* JADX INFO: renamed from: d */
    public final C4059J0 f33210d;

    /* JADX INFO: renamed from: e */
    public final C4877m0 f33211e;

    public C9314e(InterfaceC4864g src, C23408a c23408a) {
        C19981l.m26525g(src, "src");
        this.f33207a = new C9326k<>();
        C4881o0 c4881o0M7124a = C4885q0.m7124a(1, Log.LOG_LEVEL_OFF, EnumC4675a.SUSPEND);
        this.f33208b = c4881o0M7124a;
        this.f33209c = new C4829D0(c4881o0M7124a, new C6315e(this, null));
        C4059J0 c4059j0M6221c = C4101g.m6221c(c23408a, null, EnumC4056I.LAZY, new C6313d(src, this, null), 1);
        c4059j0M6221c.mo6129G(new C0200r(this, 1));
        this.f33210d = c4059j0M6221c;
        this.f33211e = new C4877m0(new C6311c(this, null));
    }
}
