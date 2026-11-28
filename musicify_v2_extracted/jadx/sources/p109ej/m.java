package p109ej;

import Oc.c;
import com.google.android.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends AbstractList<String> implements RandomAccess, n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w f57400b = new w(new m());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f57401a;

    public m() {
        this.f57401a = new ArrayList();
    }

    @Override // p109ej.n
    public final void A0(o oVar) {
        this.f57401a.add(oVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        this.f57401a.add(i10, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(this.f57401a.size(), collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f57401a.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        ArrayList arrayList = this.f57401a;
        Object obj = arrayList.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            String strE = cVar.E();
            if (cVar.r()) {
                arrayList.set(i10, strE);
            }
            return strE;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = i.f57395a;
        try {
            String str = new String(bArr, C.UTF8_NAME);
            if (c.l(bArr, 0, bArr.length) == 0) {
                arrayList.set(i10, str);
            }
            return str;
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    @Override // p109ej.n
    public final List<?> h() {
        return Collections.unmodifiableList(this.f57401a);
    }

    @Override // p109ej.n
    public final w o() {
        return new w(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        Object objRemove = this.f57401a.remove(i10);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (objRemove instanceof c) {
            return ((c) objRemove).E();
        }
        byte[] bArr = (byte[]) objRemove;
        byte[] bArr2 = i.f57395a;
        try {
            return new String(bArr, C.UTF8_NAME);
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        Object obj2 = this.f57401a.set(i10, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof c) {
            return ((c) obj2).E();
        }
        byte[] bArr = (byte[]) obj2;
        byte[] bArr2 = i.f57395a;
        try {
            return new String(bArr, C.UTF8_NAME);
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f57401a.size();
    }

    @Override // p109ej.n
    public final c t(int i10) {
        c oVar;
        ArrayList arrayList = this.f57401a;
        Object obj = arrayList.get(i10);
        if (obj instanceof c) {
            oVar = (c) obj;
        } else if (obj instanceof String) {
            String str = (String) obj;
            o oVar2 = c.f57350a;
            try {
                oVar = new o(str.getBytes(C.UTF8_NAME));
            } catch (UnsupportedEncodingException e10) {
                throw new RuntimeException("UTF-8 not supported?", e10);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            o oVar3 = c.f57350a;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            oVar = new o(bArr2);
        }
        if (oVar != obj) {
            arrayList.set(i10, oVar);
        }
        return oVar;
    }

    public m(n nVar) {
        this.f57401a = new ArrayList(nVar.size());
        addAll(nVar);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection<? extends String> collection) {
        if (collection instanceof n) {
            collection = ((n) collection).h();
        }
        boolean zAddAll = this.f57401a.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }
}
