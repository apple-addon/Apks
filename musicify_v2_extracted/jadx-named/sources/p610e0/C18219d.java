package p610e0;

import kotlin.Unit;
import p195J3.C2533x;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: e0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18219d extends AbstractC18217b {

    /* JADX INFO: renamed from: b */
    public final String f58580b;

    /* JADX INFO: renamed from: c */
    public final int f58581c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21233l<InterfaceC18222g, Unit> f58582d;

    /* JADX WARN: Multi-variable type inference failed */
    public C18219d(Object obj, String str, int i10, InterfaceC21233l<? super InterfaceC18222g, Unit> interfaceC21233l) {
        super(obj);
        this.f58580b = str;
        this.f58581c = i10;
        this.f58582d = interfaceC21233l;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextContextMenuItem(key=");
        sb2.append(this.f58577a);
        sb2.append(", label=\"");
        sb2.append(this.f58580b);
        sb2.append("\", leadingIcon=");
        return C2533x.m4043d(sb2, this.f58581c, ')');
    }
}
