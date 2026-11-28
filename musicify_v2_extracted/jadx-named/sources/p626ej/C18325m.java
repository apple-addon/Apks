package p626ej;

import com.google.android.exoplayer2.C16311C;
import java.io.UnsupportedEncodingException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import p306Oc.C4446c;

/* JADX INFO: renamed from: ej.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18325m extends AbstractList<String> implements RandomAccess, InterfaceC18326n {

    /* JADX INFO: renamed from: b */
    public static final C18335w f58921b = new C18335w(new C18325m());

    /* JADX INFO: renamed from: a */
    public final ArrayList f58922a;

    public C18325m() {
        this.f58922a = new ArrayList();
    }

    @Override // p626ej.InterfaceC18326n
    /* JADX INFO: renamed from: A0 */
    public final void mo24432A0(C18327o c18327o) {
        this.f58922a.add(c18327o);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        this.f58922a.add(i10, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(this.f58922a.size(), collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f58922a.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        ArrayList arrayList = this.f58922a;
        Object obj = arrayList.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC18315c) {
            AbstractC18315c abstractC18315c = (AbstractC18315c) obj;
            String strM24343E = abstractC18315c.m24343E();
            if (abstractC18315c.mo24350r()) {
                arrayList.set(i10, strM24343E);
            }
            return strM24343E;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = C18321i.f58916a;
        try {
            String str = new String(bArr, C16311C.UTF8_NAME);
            if (C4446c.m6774l(bArr, 0, bArr.length) == 0) {
                arrayList.set(i10, str);
            }
            return str;
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    @Override // p626ej.InterfaceC18326n
    /* JADX INFO: renamed from: h */
    public final List<?> mo24433h() {
        return Collections.unmodifiableList(this.f58922a);
    }

    @Override // p626ej.InterfaceC18326n
    /* JADX INFO: renamed from: o */
    public final C18335w mo24434o() {
        return new C18335w(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        Object objRemove = this.f58922a.remove(i10);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (objRemove instanceof AbstractC18315c) {
            return ((AbstractC18315c) objRemove).m24343E();
        }
        byte[] bArr = (byte[]) objRemove;
        byte[] bArr2 = C18321i.f58916a;
        try {
            return new String(bArr, C16311C.UTF8_NAME);
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        Object obj2 = this.f58922a.set(i10, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof AbstractC18315c) {
            return ((AbstractC18315c) obj2).m24343E();
        }
        byte[] bArr = (byte[]) obj2;
        byte[] bArr2 = C18321i.f58916a;
        try {
            return new String(bArr, C16311C.UTF8_NAME);
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f58922a.size();
    }

    @Override // p626ej.InterfaceC18326n
    /* JADX INFO: renamed from: t */
    public final AbstractC18315c mo24435t(int i10) {
        AbstractC18315c c18327o;
        ArrayList arrayList = this.f58922a;
        Object obj = arrayList.get(i10);
        if (obj instanceof AbstractC18315c) {
            c18327o = (AbstractC18315c) obj;
        } else if (obj instanceof String) {
            String str = (String) obj;
            C18327o c18327o2 = AbstractC18315c.f58871a;
            try {
                c18327o = new C18327o(str.getBytes(C16311C.UTF8_NAME));
            } catch (UnsupportedEncodingException e10) {
                throw new RuntimeException("UTF-8 not supported?", e10);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            C18327o c18327o3 = AbstractC18315c.f58871a;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            c18327o = new C18327o(bArr2);
        }
        if (c18327o != obj) {
            arrayList.set(i10, c18327o);
        }
        return c18327o;
    }

    public C18325m(InterfaceC18326n interfaceC18326n) {
        this.f58922a = new ArrayList(interfaceC18326n.size());
        addAll(interfaceC18326n);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection<? extends String> collection) {
        if (collection instanceof InterfaceC18326n) {
            collection = ((InterfaceC18326n) collection).mo24433h();
        }
        boolean zAddAll = this.f58922a.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }
}
