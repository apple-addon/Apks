package p173i1;

import kotlin.jvm.internal.F;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: renamed from: i1.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5050g extends n implements l<AbstractC5051h, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F<AbstractC5051h> f59492a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5050g(F<AbstractC5051h> f10) {
        super(1);
        this.f59492a = f10;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, i1.h, java.lang.Object] */
    @Override // p308oi.l
    public final Boolean invoke(AbstractC5051h abstractC5051h) {
        AbstractC5051h abstractC5051h2 = abstractC5051h;
        F<AbstractC5051h> f10 = this.f59492a;
        AbstractC5051h abstractC5051h3 = f10.f62969a;
        if (abstractC5051h3 == null && abstractC5051h2.f59495Q) {
            f10.f62969a = abstractC5051h2;
        } else if (abstractC5051h3 != null) {
            abstractC5051h2.getClass();
        }
        return Boolean.TRUE;
    }
}
