package p581cb;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p418U.C6509L;
import p418U.InterfaceC6526l;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: cb.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C10214Y implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37414a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6509L f37415b;

    public /* synthetic */ C10214Y(C6509L c6509l, int i10) {
        this.f37414a = i10;
        this.f37415b = c6509l;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        boolean z10;
        switch (this.f37414a) {
            case 0:
                C6509L c6509l = this.f37415b;
                return Boolean.valueOf(c6509l.m8757h() > 0 || c6509l.m8758i() > 0);
            default:
                List<InterfaceC6526l> listMo8799h = this.f37415b.m8759j().mo8799h();
                if ((listMo8799h instanceof Collection) && listMo8799h.isEmpty()) {
                    z10 = false;
                } else {
                    Iterator<T> it = listMo8799h.iterator();
                    while (it.hasNext()) {
                        z10 = true;
                        if (((InterfaceC6526l) it.next()).getIndex() == 1) {
                        }
                    }
                    z10 = false;
                }
                return Boolean.valueOf(z10);
        }
    }
}
