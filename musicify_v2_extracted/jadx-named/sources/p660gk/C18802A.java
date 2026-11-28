package p660gk;

import bi.C10085x;
import ck.C10375a;
import dk.AbstractC18181i;
import dk.AbstractC18182j;
import dk.InterfaceC18177e;
import fk.C18522K;
import fk.C18566o0;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p296O2.C4315j;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: gk.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18802A implements InterfaceC10091c<C18830y> {

    /* JADX INFO: renamed from: a */
    public static final C18802A f60452a = new C18802A();

    /* JADX INFO: renamed from: b */
    public static final a f60453b = a.f60454b;

    /* JADX INFO: renamed from: gk.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC18177e {

        /* JADX INFO: renamed from: b */
        public static final a f60454b = new a();

        /* JADX INFO: renamed from: c */
        public static final String f60455c = "kotlinx.serialization.json.JsonObject";

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C18522K f60456a;

        public a() {
            C18566o0 c18566o0 = C18566o0.f59891a;
            this.f60456a = C10375a.m14869a(C18819n.f60492a).f59824c;
        }

        @Override // dk.InterfaceC18177e
        /* JADX INFO: renamed from: b */
        public final boolean mo24195b() {
            this.f60456a.getClass();
            return false;
        }

        @Override // dk.InterfaceC18177e
        /* JADX INFO: renamed from: c */
        public final int mo24196c(String name) {
            C19981l.m26525g(name, "name");
            return this.f60456a.mo24196c(name);
        }

        @Override // dk.InterfaceC18177e
        /* JADX INFO: renamed from: d */
        public final int mo24197d() {
            this.f60456a.getClass();
            return 2;
        }

        @Override // dk.InterfaceC18177e
        /* JADX INFO: renamed from: e */
        public final String mo24198e(int i10) {
            this.f60456a.getClass();
            return String.valueOf(i10);
        }

        @Override // dk.InterfaceC18177e
        /* JADX INFO: renamed from: f */
        public final List<Annotation> mo24199f(int i10) {
            this.f60456a.mo24199f(i10);
            return C10085x.f36819a;
        }

        @Override // dk.InterfaceC18177e
        /* JADX INFO: renamed from: g */
        public final InterfaceC18177e mo24200g(int i10) {
            return this.f60456a.mo24200g(i10);
        }

        @Override // dk.InterfaceC18177e
        public final List<Annotation> getAnnotations() {
            this.f60456a.getClass();
            return C10085x.f36819a;
        }

        @Override // dk.InterfaceC18177e
        public final AbstractC18181i getKind() {
            this.f60456a.getClass();
            return AbstractC18182j.c.f58490a;
        }

        @Override // dk.InterfaceC18177e
        /* JADX INFO: renamed from: h */
        public final String mo24201h() {
            return f60455c;
        }

        @Override // dk.InterfaceC18177e
        /* JADX INFO: renamed from: i */
        public final boolean mo24202i(int i10) {
            this.f60456a.mo24202i(i10);
            return false;
        }

        @Override // dk.InterfaceC18177e
        public final boolean isInline() {
            this.f60456a.getClass();
            return false;
        }
    }

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        C4315j.m6547b(decoder);
        C18566o0 c18566o0 = C18566o0.f59891a;
        return new C18830y(C10375a.m14869a(C18819n.f60492a).deserialize(decoder));
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return f60453b;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        C18830y value = (C18830y) obj;
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        C4315j.m6548c(encoder);
        C18566o0 c18566o0 = C18566o0.f59891a;
        C10375a.m14869a(C18819n.f60492a).serialize(encoder, value);
    }
}
