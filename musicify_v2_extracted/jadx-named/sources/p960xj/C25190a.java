package p960xj;

import java.util.ArrayList;

/* JADX INFO: renamed from: xj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25190a extends ArrayList<InterfaceC25199j> implements InterfaceC25198i {
    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof InterfaceC25199j) {
            return super.contains((InterfaceC25199j) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof InterfaceC25199j) {
            return super.indexOf((InterfaceC25199j) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof InterfaceC25199j) {
            return super.lastIndexOf((InterfaceC25199j) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof InterfaceC25199j) {
            return super.remove((InterfaceC25199j) obj);
        }
        return false;
    }
}
