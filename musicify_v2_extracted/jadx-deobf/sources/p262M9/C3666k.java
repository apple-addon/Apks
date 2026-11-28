package p262M9;

import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9129A;
import androidx.lifecycle.InterfaceC9131C;
import bi.C10083v;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.C19981l;
import p298O4.C4386s;

/* JADX INFO: renamed from: M9.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3666k implements InterfaceC9129A {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3667l f12497a;

    /* JADX INFO: renamed from: M9.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12498a;

        static {
            int[] iArr = new int[AbstractC9187u.a.values().length];
            try {
                iArr[AbstractC9187u.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC9187u.a.ON_RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC9187u.a.ON_STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC9187u.a.ON_DESTROY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f12498a = iArr;
        }
    }

    public C3666k(C3667l c3667l) {
        this.f12497a = c3667l;
    }

    @Override // androidx.lifecycle.InterfaceC9129A
    /* JADX INFO: renamed from: i */
    public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
        int iNextIndex;
        int i10 = a.f12498a[aVar.ordinal()];
        C3667l c3667l = this.f12497a;
        if (i10 == 1) {
            DialogFragment dialogFragment = (DialogFragment) interfaceC9131C;
            Iterable iterable = (Iterable) c3667l.m6691b().f14890e.f16334a.getValue();
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    if (C19981l.m26521c(((C4386s) it.next()).f14913f, dialogFragment.getTag())) {
                        return;
                    }
                }
            }
            ExtensionsKt.m19317w(dialogFragment);
            return;
        }
        Object obj = null;
        if (i10 == 2) {
            DialogFragment dialogFragment2 = (DialogFragment) interfaceC9131C;
            for (Object obj2 : (Iterable) c3667l.m6691b().f14891f.f16334a.getValue()) {
                if (C19981l.m26521c(((C4386s) obj2).f14913f, dialogFragment2.getTag())) {
                    obj = obj2;
                }
            }
            C4386s c4386s = (C4386s) obj;
            if (c4386s != null) {
                c3667l.m6691b().mo6700b(c4386s);
                return;
            }
            return;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                return;
            }
            DialogFragment dialogFragment3 = (DialogFragment) interfaceC9131C;
            for (Object obj3 : (Iterable) c3667l.m6691b().f14891f.f16334a.getValue()) {
                if (C19981l.m26521c(((C4386s) obj3).f14913f, dialogFragment3.getTag())) {
                    obj = obj3;
                }
            }
            C4386s c4386s2 = (C4386s) obj;
            if (c4386s2 != null) {
                c3667l.m6691b().mo6700b(c4386s2);
            }
            dialogFragment3.getLifecycle().mo12772d(this);
            return;
        }
        DialogFragment dialogFragment4 = (DialogFragment) interfaceC9131C;
        if (dialogFragment4.requireDialog().isShowing()) {
            return;
        }
        List list = (List) c3667l.m6691b().f14890e.f16334a.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                if (C19981l.m26521c(((C4386s) listIterator.previous()).f14913f, dialogFragment4.getTag())) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            } else {
                iNextIndex = -1;
                break;
            }
        }
        C4386s c4386s3 = (C4386s) C10083v.m14449e0(iNextIndex, list);
        if (!C19981l.m26521c(C10083v.m14457m0(list), c4386s3)) {
            dialogFragment4.toString();
        }
        if (c4386s3 != null) {
            c3667l.m5677l(iNextIndex, c4386s3, false);
        }
    }
}
