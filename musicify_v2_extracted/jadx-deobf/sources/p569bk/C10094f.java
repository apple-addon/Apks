package p569bk;

import ai.C8535l;
import ai.EnumC8536m;
import bi.C10085x;
import dk.InterfaceC18177e;
import fk.AbstractC18539b;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p116F7.C1323f;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: bk.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10094f<T> extends AbstractC18539b<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23815d<T> f36911a;

    /* JADX INFO: renamed from: b */
    public final List<? extends Annotation> f36912b;

    /* JADX INFO: renamed from: c */
    public final Object f36913c;

    public C10094f(InterfaceC23815d<T> baseClass) {
        C19981l.m26525g(baseClass, "baseClass");
        this.f36911a = baseClass;
        this.f36912b = C10085x.f36819a;
        this.f36913c = C8535l.m11030a(EnumC8536m.PUBLICATION, new C1323f(this, 5));
    }

    @Override // fk.AbstractC18539b
    /* JADX INFO: renamed from: c */
    public final InterfaceC23815d<T> mo14487c() {
        return this.f36911a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return (InterfaceC18177e) this.f36913c.getValue();
    }

    public final String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + this.f36911a + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C10094f(InterfaceC23815d<T> baseClass, Annotation[] annotationArr) {
        this(baseClass);
        C19981l.m26525g(baseClass, "baseClass");
        this.f36912b = C20236f0.m26722d(annotationArr);
    }
}
