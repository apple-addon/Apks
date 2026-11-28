package p518zd;

import com.fasterxml.jackson.core.f;
import java.io.IOException;
import p164hd.InterfaceC5015i;
import p303od.c;
import p303od.i;
import p303od.l;
import p303od.w;
import p440vd.d;
import p478xd.h;

/* JADX INFO: renamed from: zd.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p323pd.a
public final class C7064e extends T<Object> implements h {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f87409c;

    /* JADX INFO: renamed from: zd.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends T<Object> implements h {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f87410c;

        public a(boolean z10) {
            super(z10 ? Boolean.TYPE : Boolean.class);
            this.f87410c = z10;
        }

        @Override // p478xd.h
        public final l<?> a(w wVar, c cVar) throws i {
            InterfaceC5015i.d dVarK = U.k(wVar, cVar, Boolean.class);
            return (dVarK == null || dVarK.f59204b.a()) ? this : new C7064e(this.f87410c);
        }

        @Override // p303od.l
        public final void f(Object obj, f fVar, w wVar) throws IOException {
            fVar.u(!Boolean.FALSE.equals(obj) ? 1 : 0);
        }

        @Override // p518zd.T, p303od.l
        public final void g(Object obj, f fVar, w wVar, d dVar) throws IOException {
            fVar.k(Boolean.TRUE.equals(obj));
        }
    }

    public C7064e(boolean z10) {
        super(z10 ? Boolean.TYPE : Boolean.class);
        this.f87409c = z10;
    }

    @Override // p478xd.h
    public final l<?> a(w wVar, c cVar) throws i {
        InterfaceC5015i.d dVarK = U.k(wVar, cVar, Boolean.class);
        return (dVarK == null || !dVarK.f59204b.a()) ? this : new a(this.f87409c);
    }

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        fVar.k(Boolean.TRUE.equals(obj));
    }

    @Override // p518zd.T, p303od.l
    public final void g(Object obj, f fVar, w wVar, d dVar) throws IOException {
        fVar.k(Boolean.TRUE.equals(obj));
    }
}
