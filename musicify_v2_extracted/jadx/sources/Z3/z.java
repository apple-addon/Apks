package Z3;

import C3.d0;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f28139c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28140a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f28141b = -1;

    public final boolean a(String str) {
        Matcher matcher = f28139c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            int i10 = d0.f1720a;
            int i11 = Integer.parseInt(strGroup, 16);
            int i12 = Integer.parseInt(matcher.group(2), 16);
            if (i11 <= 0 && i12 <= 0) {
                return false;
            }
            this.f28140a = i11;
            this.f28141b = i12;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0034  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(p509z3.z zVar) {
        z3.z.a aVar;
        z3.z.a aVar2;
        zVar.getClass();
        Uf.E.b bVar = Uf.E.f22670b;
        Uf.E.a aVar3 = new Uf.E.a();
        for (z3.z.a aVar4 : zVar.f87227a) {
            if (p274n4.e.class.isAssignableFrom(aVar4.getClass())) {
                aVar2 = (z3.z.a) p274n4.e.class.cast(aVar4);
                if (!((p274n4.e) aVar2).f65697c.equals("iTunSMPB")) {
                    aVar2 = null;
                }
            } else {
                aVar2 = null;
            }
            if (aVar2 != null) {
                aVar3.c(aVar2);
            }
        }
        Uf.E.b bVarListIterator = aVar3.g().listIterator(0);
        while (bVarListIterator.hasNext()) {
            if (a(((p274n4.e) bVarListIterator.next()).f65698d)) {
                return;
            }
        }
        y yVar = new y();
        zVar.getClass();
        Uf.E.b bVar2 = Uf.E.f22670b;
        Uf.E.a aVar5 = new Uf.E.a();
        for (z3.z.a aVar6 : zVar.f87227a) {
            if (p274n4.j.class.isAssignableFrom(aVar6.getClass())) {
                aVar = (z3.z.a) p274n4.j.class.cast(aVar6);
                if (!yVar.apply(aVar)) {
                    aVar = null;
                }
            } else {
                aVar = null;
            }
            if (aVar != null) {
                aVar5.c(aVar);
            }
        }
        Uf.E.b bVarListIterator2 = aVar5.g().listIterator(0);
        while (bVarListIterator2.hasNext() && !a(((p274n4.j) bVarListIterator2.next()).f65712d)) {
        }
    }
}
