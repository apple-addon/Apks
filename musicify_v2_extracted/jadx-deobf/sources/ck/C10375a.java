package ck;

import fk.C18523L;
import fk.C18535Y;
import fk.C18566o0;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;

/* JADX INFO: renamed from: ck.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10375a {
    /* JADX INFO: renamed from: a */
    public static final C18523L m14869a(InterfaceC10091c valueSerializer) {
        C18566o0 c18566o0 = C18566o0.f59891a;
        C19981l.m26525g(valueSerializer, "valueSerializer");
        return new C18523L(c18566o0, valueSerializer);
    }

    /* JADX INFO: renamed from: b */
    public static final <T> InterfaceC10091c<T> m14870b(InterfaceC10091c<T> interfaceC10091c) {
        C19981l.m26525g(interfaceC10091c, "<this>");
        return interfaceC10091c.getDescriptor().mo24195b() ? interfaceC10091c : new C18535Y(interfaceC10091c);
    }
}
