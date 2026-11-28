package p020Ak;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Unit;
import p042Bk.InterfaceC0456w;
import p721jk.AbstractC19574C;
import p721jk.AbstractC19577F;
import p721jk.C19576E;
import p939wk.C24742f;

/* JADX INFO: renamed from: Ak.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0184b extends InterfaceC0190h.a {

    /* JADX INFO: renamed from: Ak.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC0190h<AbstractC19577F, AbstractC19577F> {

        /* JADX INFO: renamed from: a */
        public static final a f619a = new a();

        @Override // p020Ak.InterfaceC0190h
        public final AbstractC19577F convert(AbstractC19577F abstractC19577F) throws IOException {
            AbstractC19577F abstractC19577F2 = abstractC19577F;
            try {
                C24742f c24742f = new C24742f();
                abstractC19577F2.mo394h().mo30730T(c24742f);
                return new C19576E(abstractC19577F2.mo393c(), abstractC19577F2.mo392b(), c24742f);
            } finally {
                abstractC19577F2.close();
            }
        }
    }

    /* JADX INFO: renamed from: Ak.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC0190h<AbstractC19574C, AbstractC19574C> {

        /* JADX INFO: renamed from: a */
        public static final b f620a = new b();

        @Override // p020Ak.InterfaceC0190h
        public final AbstractC19574C convert(AbstractC19574C abstractC19574C) throws IOException {
            return abstractC19574C;
        }
    }

    /* JADX INFO: renamed from: Ak.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC0190h<AbstractC19577F, AbstractC19577F> {

        /* JADX INFO: renamed from: a */
        public static final c f621a = new c();

        @Override // p020Ak.InterfaceC0190h
        public final AbstractC19577F convert(AbstractC19577F abstractC19577F) throws IOException {
            return abstractC19577F;
        }
    }

    /* JADX INFO: renamed from: Ak.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC0190h<Object, String> {

        /* JADX INFO: renamed from: a */
        public static final d f622a = new d();

        @Override // p020Ak.InterfaceC0190h
        public final String convert(Object obj) throws IOException {
            return obj.toString();
        }
    }

    /* JADX INFO: renamed from: Ak.b$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC0190h<AbstractC19577F, Unit> {

        /* JADX INFO: renamed from: a */
        public static final e f623a = new e();

        @Override // p020Ak.InterfaceC0190h
        public final Unit convert(AbstractC19577F abstractC19577F) throws IOException {
            abstractC19577F.close();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Ak.b$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements InterfaceC0190h<AbstractC19577F, Void> {

        /* JADX INFO: renamed from: a */
        public static final f f624a = new f();

        @Override // p020Ak.InterfaceC0190h
        public final Void convert(AbstractC19577F abstractC19577F) throws IOException {
            abstractC19577F.close();
            return null;
        }
    }

    @Override // p020Ak.InterfaceC0190h.a
    /* JADX INFO: renamed from: a */
    public final InterfaceC0190h mo372a(Type type) {
        if (AbstractC19574C.class.isAssignableFrom(C0182K.m361e(type))) {
            return b.f620a;
        }
        return null;
    }

    @Override // p020Ak.InterfaceC0190h.a
    /* JADX INFO: renamed from: b */
    public final InterfaceC0190h<AbstractC19577F, ?> mo373b(Type type, Annotation[] annotationArr, C0178G c0178g) {
        if (type == AbstractC19577F.class) {
            return C0182K.m364h(InterfaceC0456w.class, annotationArr) ? c.f621a : a.f619a;
        }
        if (type == Void.class) {
            return f.f624a;
        }
        if (C0182K.m365i(type)) {
            return e.f623a;
        }
        return null;
    }
}
