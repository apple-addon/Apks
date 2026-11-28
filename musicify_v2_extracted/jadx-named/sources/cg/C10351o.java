package cg;

import bg.AbstractC10027f;
import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.C17760o;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17722P;
import java.security.GeneralSecurityException;
import p696ig.C19179E;
import p696ig.C19180F;
import p696ig.C19211y;
import p717jg.C19560s;

/* JADX INFO: renamed from: cg.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10351o extends AbstractC10027f<C19179E> {

    /* JADX INFO: renamed from: cg.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC10027f.a<C19180F, C19179E> {
        public a() {
            super(C19180F.class);
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: a */
        public final C19179E mo14273a(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
            C19179E.b bVarM25439u = C19179E.m25439u();
            bVarM25439u.m23008h();
            C19179E.m25438r((C19179E) bVarM25439u.f57008b, (C19180F) interfaceC17722P);
            C10351o.this.getClass();
            bVarM25439u.m23008h();
            C19179E.m25437q((C19179E) bVarM25439u.f57008b);
            return bVarM25439u.m23006f();
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: b */
        public final InterfaceC17722P mo14274b(AbstractC17746h abstractC17746h) throws C17777z {
            return C19180F.m25444r(abstractC17746h, C17760o.m22927a());
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: c */
        public final /* bridge */ /* synthetic */ void mo14275c(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
        }
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: a */
    public final String mo14267a() {
        return "type.googleapis.com/google.crypto.tink.KmsAeadKey";
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: c */
    public final AbstractC10027f.a<C19180F, C19179E> mo14269c() {
        return new a();
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: d */
    public final C19211y.c mo14270d() {
        return C19211y.c.REMOTE;
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: e */
    public final InterfaceC17722P mo14271e(AbstractC17746h abstractC17746h) throws C17777z {
        return C19179E.m25440v(abstractC17746h, C17760o.m22927a());
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: f */
    public final void mo14272f(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
        C19560s.m25942c(((C19179E) interfaceC17722P).m25442t());
    }
}
