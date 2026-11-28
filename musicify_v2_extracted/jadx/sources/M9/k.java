package M9;

import O4.C1808s;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.A;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f12345a;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12346a;

        static {
            int[] iArr = new int[AbstractC2922u.a.values().length];
            try {
                iArr[AbstractC2922u.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC2922u.a.ON_RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC2922u.a.ON_STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC2922u.a.ON_DESTROY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f12346a = iArr;
        }
    }

    public k(l lVar) {
        this.f12345a = lVar;
    }

    @Override // androidx.lifecycle.A
    public final void i(C c10, AbstractC2922u.a aVar) {
        int iNextIndex;
        int i10 = a.f12346a[aVar.ordinal()];
        l lVar = this.f12345a;
        if (i10 == 1) {
            DialogFragment dialogFragment = (DialogFragment) c10;
            Iterable iterable = (Iterable) lVar.b().f14702e.f16135a.getValue();
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    if (kotlin.jvm.internal.l.c(((C1808s) it.next()).f14725f, dialogFragment.getTag())) {
                        return;
                    }
                }
            }
            ExtensionsKt.w(dialogFragment);
            return;
        }
        Object obj = null;
        if (i10 == 2) {
            DialogFragment dialogFragment2 = (DialogFragment) c10;
            for (Object obj2 : (Iterable) lVar.b().f14703f.f16135a.getValue()) {
                if (kotlin.jvm.internal.l.c(((C1808s) obj2).f14725f, dialogFragment2.getTag())) {
                    obj = obj2;
                }
            }
            C1808s c1808s = (C1808s) obj;
            if (c1808s != null) {
                lVar.b().b(c1808s);
                return;
            }
            return;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                return;
            }
            DialogFragment dialogFragment3 = (DialogFragment) c10;
            for (Object obj3 : (Iterable) lVar.b().f14703f.f16135a.getValue()) {
                if (kotlin.jvm.internal.l.c(((C1808s) obj3).f14725f, dialogFragment3.getTag())) {
                    obj = obj3;
                }
            }
            C1808s c1808s2 = (C1808s) obj;
            if (c1808s2 != null) {
                lVar.b().b(c1808s2);
            }
            dialogFragment3.getLifecycle().d(this);
            return;
        }
        DialogFragment dialogFragment4 = (DialogFragment) c10;
        if (dialogFragment4.requireDialog().isShowing()) {
            return;
        }
        List list = (List) lVar.b().f14702e.f16135a.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                if (kotlin.jvm.internal.l.c(((C1808s) listIterator.previous()).f14725f, dialogFragment4.getTag())) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            } else {
                iNextIndex = -1;
                break;
            }
        }
        C1808s c1808s3 = (C1808s) v.e0(iNextIndex, list);
        if (!kotlin.jvm.internal.l.c(v.m0(list), c1808s3)) {
            dialogFragment4.toString();
        }
        if (c1808s3 != null) {
            lVar.l(iNextIndex, c1808s3, false);
        }
    }
}
