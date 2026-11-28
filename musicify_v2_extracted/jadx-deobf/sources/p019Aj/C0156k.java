package p019Aj;

import dj.C18167f;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1168v;
import p149Gj.C1723n;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Aj.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0156k {

    /* JADX INFO: renamed from: a */
    public final C18167f f490a;

    /* JADX INFO: renamed from: b */
    public final C1723n f491b;

    /* JADX INFO: renamed from: c */
    public final Collection<C18167f> f492c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21233l<InterfaceC1168v, String> f493d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC0151f[] f494e;

    public C0156k() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0156k(C18167f c18167f, C1723n c1723n, Collection<C18167f> collection, InterfaceC21233l<? super InterfaceC1168v, String> interfaceC21233l, InterfaceC0151f... interfaceC0151fArr) {
        this.f490a = c18167f;
        this.f491b = c1723n;
        this.f492c = collection;
        this.f493d = interfaceC21233l;
        this.f494e = interfaceC0151fArr;
    }

    public /* synthetic */ C0156k(C18167f c18167f, InterfaceC0151f[] interfaceC0151fArr) {
        this(c18167f, interfaceC0151fArr, C0153h.f487a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0156k(C18167f name, InterfaceC0151f[] interfaceC0151fArr, InterfaceC21233l<? super InterfaceC1168v, String> interfaceC21233l) {
        this(name, null, null, interfaceC21233l, (InterfaceC0151f[]) Arrays.copyOf(interfaceC0151fArr, interfaceC0151fArr.length));
        C19981l.m26525g(name, "name");
    }

    public /* synthetic */ C0156k(Set set, InterfaceC0151f[] interfaceC0151fArr) {
        this(set, interfaceC0151fArr, C0155j.f489a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0156k(Collection<C18167f> nameList, InterfaceC0151f[] interfaceC0151fArr, InterfaceC21233l<? super InterfaceC1168v, String> interfaceC21233l) {
        this(null, null, nameList, interfaceC21233l, (InterfaceC0151f[]) Arrays.copyOf(interfaceC0151fArr, interfaceC0151fArr.length));
        C19981l.m26525g(nameList, "nameList");
    }
}
