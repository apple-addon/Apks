package fk;

import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18340c;

/* JADX INFO: renamed from: fk.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC18537a<Element, Collection, Builder> implements InterfaceC10091c<Collection> {
    /* JADX INFO: renamed from: a */
    public abstract Builder mo24709a();

    /* JADX INFO: renamed from: b */
    public abstract int mo24710b(Builder builder);

    /* JADX INFO: renamed from: c */
    public abstract Iterator<Element> mo24711c(Collection collection);

    /* JADX INFO: renamed from: d */
    public abstract int mo24704d(Collection collection);

    @Override // p569bk.InterfaceC10090b
    public Collection deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        return (Collection) m24717e(decoder);
    }

    /* JADX INFO: renamed from: e */
    public final Object m24717e(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        Builder builderMo24709a = mo24709a();
        int iMo24710b = mo24710b(builderMo24709a);
        InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(getDescriptor());
        while (true) {
            int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(getDescriptor());
            if (iMo24451v0 == -1) {
                interfaceC18338aMo24117e.mo3436c(getDescriptor());
                return mo24712h(builderMo24709a);
            }
            mo24705f(interfaceC18338aMo24117e, iMo24451v0 + iMo24710b, builderMo24709a);
        }
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo24705f(InterfaceC18338a interfaceC18338a, int i10, Object obj);

    /* JADX INFO: renamed from: g */
    public abstract Builder mo24706g(Collection collection);

    /* JADX INFO: renamed from: h */
    public abstract Collection mo24712h(Builder builder);
}
