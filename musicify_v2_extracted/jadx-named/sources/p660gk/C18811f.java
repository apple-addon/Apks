package p660gk;

import bi.C10085x;
import dk.AbstractC18181i;
import dk.AbstractC18182j;
import dk.InterfaceC18177e;
import fk.C18543d;
import fk.C18545e;
import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p296O2.C4315j;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18339b;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: gk.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18811f implements InterfaceC10091c<C18809d> {

    /* JADX INFO: renamed from: a */
    public static final C18811f f60465a = new C18811f();

    /* JADX INFO: renamed from: b */
    public static final a f60466b = a.f60467b;

    /* JADX INFO: renamed from: gk.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC18177e {

        /* JADX INFO: renamed from: b */
        public static final a f60467b = new a();

        /* JADX INFO: renamed from: c */
        public static final String f60468c = "kotlinx.serialization.json.JsonArray";

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C18543d f60469a = new C18543d(C18819n.f60492a.getDescriptor());

        @Override // dk.InterfaceC18177e
        /* JADX INFO: renamed from: b */
        public final boolean mo24195b() {
            this.f60469a.getClass();
            return false;
        }

        @Override // dk.InterfaceC18177e
        /* JADX INFO: renamed from: c */
        public final int mo24196c(String name) {
            C19981l.m26525g(name, "name");
            return this.f60469a.mo24196c(name);
        }

        @Override // dk.InterfaceC18177e
        /* JADX INFO: renamed from: d */
        public final int mo24197d() {
            this.f60469a.getClass();
            return 1;
        }

        @Override // dk.InterfaceC18177e
        /* JADX INFO: renamed from: e */
        public final String mo24198e(int i10) {
            this.f60469a.getClass();
            return String.valueOf(i10);
        }

        @Override // dk.InterfaceC18177e
        /* JADX INFO: renamed from: f */
        public final List<Annotation> mo24199f(int i10) {
            this.f60469a.mo24199f(i10);
            return C10085x.f36819a;
        }

        @Override // dk.InterfaceC18177e
        /* JADX INFO: renamed from: g */
        public final InterfaceC18177e mo24200g(int i10) {
            return this.f60469a.mo24200g(i10);
        }

        @Override // dk.InterfaceC18177e
        public final List<Annotation> getAnnotations() {
            this.f60469a.getClass();
            return C10085x.f36819a;
        }

        @Override // dk.InterfaceC18177e
        public final AbstractC18181i getKind() {
            this.f60469a.getClass();
            return AbstractC18182j.b.f58489a;
        }

        @Override // dk.InterfaceC18177e
        /* JADX INFO: renamed from: h */
        public final String mo24201h() {
            return f60468c;
        }

        @Override // dk.InterfaceC18177e
        /* JADX INFO: renamed from: i */
        public final boolean mo24202i(int i10) {
            this.f60469a.mo24202i(i10);
            return false;
        }

        @Override // dk.InterfaceC18177e
        public final boolean isInline() {
            this.f60469a.getClass();
            return false;
        }
    }

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        C4315j.m6547b(decoder);
        return new C18809d((List) new C18545e(C18819n.f60492a).deserialize(decoder));
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return f60466b;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        C18809d value = (C18809d) obj;
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        C4315j.m6548c(encoder);
        C18819n c18819n = C18819n.f60492a;
        C18543d c18543d = new C18543d(c18819n.getDescriptor());
        int size = value.size();
        InterfaceC18339b interfaceC18339bM24456t = encoder.m24456t(c18543d);
        Iterator<AbstractC18817l> it = value.iterator();
        for (int i10 = 0; i10 < size; i10++) {
            interfaceC18339bM24456t.mo3458v(c18543d, i10, c18819n, it.next());
        }
        interfaceC18339bM24456t.mo3436c(c18543d);
    }
}
