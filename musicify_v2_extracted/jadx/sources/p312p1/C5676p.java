package p312p1;

import T0.J;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: renamed from: p1.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5676p extends n implements l<J, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68006a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5676p(int i10) {
        super(1);
        this.f68006a = i10;
    }

    @Override // p308oi.l
    public final Boolean invoke(J j10) {
        return Boolean.valueOf(j10.v(this.f68006a));
    }
}
