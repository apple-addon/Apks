package p339Q3;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import p112F3.C1254l;
import p339Q3.InterfaceC4725a;
import p441V3.C7037k;
import p987z3.C25708I;

/* JADX INFO: renamed from: Q3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4726b<T extends InterfaceC4725a<T>> implements C7037k.a<T> {

    /* JADX INFO: renamed from: a */
    public final C7037k.a<? extends T> f15852a;

    /* JADX INFO: renamed from: b */
    public final List<C25708I> f15853b;

    public C4726b(C7037k.a<? extends T> aVar, List<C25708I> list) {
        this.f15852a = aVar;
        this.f15853b = list;
    }

    @Override // p441V3.C7037k.a
    /* JADX INFO: renamed from: a */
    public final Object mo5617a(Uri uri, C1254l c1254l) throws IOException {
        InterfaceC4725a interfaceC4725a = (InterfaceC4725a) this.f15852a.mo5617a(uri, c1254l);
        List<C25708I> list = this.f15853b;
        return (list == null || list.isEmpty()) ? interfaceC4725a : (InterfaceC4725a) interfaceC4725a.copy(list);
    }
}
