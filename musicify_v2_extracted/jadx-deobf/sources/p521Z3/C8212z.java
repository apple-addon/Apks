package p521Z3;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p047C3.C0519d0;
import p434Uf.AbstractC6765E;
import p773n4.C20740e;
import p773n4.C20745j;
import p987z3.C25747z;

/* JADX INFO: renamed from: Z3.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8212z {

    /* JADX INFO: renamed from: c */
    public static final Pattern f28537c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a */
    public int f28538a = -1;

    /* JADX INFO: renamed from: b */
    public int f28539b = -1;

    /* JADX INFO: renamed from: a */
    public final boolean m10750a(String str) {
        Matcher matcher = f28537c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            int i10 = C0519d0.f1713a;
            int i11 = Integer.parseInt(strGroup, 16);
            int i12 = Integer.parseInt(matcher.group(2), 16);
            if (i11 <= 0 && i12 <= 0) {
                return false;
            }
            this.f28538a = i11;
            this.f28539b = i12;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0034  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final void m10751b(C25747z c25747z) {
        C25747z.a aVar;
        C25747z.a aVar2;
        c25747z.getClass();
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        AbstractC6765E.a aVar3 = new AbstractC6765E.a();
        for (C25747z.a aVar4 : c25747z.f89172a) {
            if (C20740e.class.isAssignableFrom(aVar4.getClass())) {
                aVar2 = (C25747z.a) C20740e.class.cast(aVar4);
                if (!((C20740e) aVar2).f67353c.equals("iTunSMPB")) {
                    aVar2 = null;
                }
            } else {
                aVar2 = null;
            }
            if (aVar2 != null) {
                aVar3.m9111c(aVar2);
            }
        }
        AbstractC6765E.b bVarListIterator = aVar3.m9128g().listIterator(0);
        while (bVarListIterator.hasNext()) {
            if (m10750a(((C20740e) bVarListIterator.next()).f67354d)) {
                return;
            }
        }
        C8211y c8211y = new C8211y();
        c25747z.getClass();
        AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
        AbstractC6765E.a aVar5 = new AbstractC6765E.a();
        for (C25747z.a aVar6 : c25747z.f89172a) {
            if (C20745j.class.isAssignableFrom(aVar6.getClass())) {
                aVar = (C25747z.a) C20745j.class.cast(aVar6);
                if (!c8211y.apply(aVar)) {
                    aVar = null;
                }
            } else {
                aVar = null;
            }
            if (aVar != null) {
                aVar5.m9111c(aVar);
            }
        }
        AbstractC6765E.b bVarListIterator2 = aVar5.m9128g().listIterator(0);
        while (bVarListIterator2.hasNext() && !m10750a(((C20745j) bVarListIterator2.next()).f67368d)) {
        }
    }
}
