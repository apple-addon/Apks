package p593d2;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: d2.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C18037f implements InterfaceC18035d {

    /* JADX INFO: renamed from: d */
    public final AbstractC18047p f58035d;

    /* JADX INFO: renamed from: f */
    public int f58037f;

    /* JADX INFO: renamed from: g */
    public int f58038g;

    /* JADX INFO: renamed from: a */
    public AbstractC18047p f58032a = null;

    /* JADX INFO: renamed from: b */
    public boolean f58033b = false;

    /* JADX INFO: renamed from: c */
    public boolean f58034c = false;

    /* JADX INFO: renamed from: e */
    public a f58036e = a.UNKNOWN;

    /* JADX INFO: renamed from: h */
    public int f58039h = 1;

    /* JADX INFO: renamed from: i */
    public C18038g f58040i = null;

    /* JADX INFO: renamed from: j */
    public boolean f58041j = false;

    /* JADX INFO: renamed from: k */
    public final ArrayList f58042k = new ArrayList();

    /* JADX INFO: renamed from: l */
    public final ArrayList f58043l = new ArrayList();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: d2.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a BASELINE;
        public static final a BOTTOM;
        public static final a HORIZONTAL_DIMENSION;
        public static final a LEFT;
        public static final a RIGHT;
        public static final a TOP;
        public static final a UNKNOWN;
        public static final a VERTICAL_DIMENSION;

        static {
            a aVar = new a("UNKNOWN", 0);
            UNKNOWN = aVar;
            a aVar2 = new a("HORIZONTAL_DIMENSION", 1);
            HORIZONTAL_DIMENSION = aVar2;
            a aVar3 = new a("VERTICAL_DIMENSION", 2);
            VERTICAL_DIMENSION = aVar3;
            a aVar4 = new a("LEFT", 3);
            LEFT = aVar4;
            a aVar5 = new a("RIGHT", 4);
            RIGHT = aVar5;
            a aVar6 = new a("TOP", 5);
            TOP = aVar6;
            a aVar7 = new a("BOTTOM", 6);
            BOTTOM = aVar7;
            a aVar8 = new a("BASELINE", 7);
            BASELINE = aVar8;
            $VALUES = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    public C18037f(AbstractC18047p abstractC18047p) {
        this.f58035d = abstractC18047p;
    }

    @Override // p593d2.InterfaceC18035d
    /* JADX INFO: renamed from: a */
    public final void mo24022a(InterfaceC18035d interfaceC18035d) {
        ArrayList<C18037f> arrayList = this.f58043l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((C18037f) it.next()).f58041j) {
                return;
            }
        }
        this.f58034c = true;
        AbstractC18047p abstractC18047p = this.f58032a;
        if (abstractC18047p != null) {
            abstractC18047p.mo24022a(this);
        }
        if (this.f58033b) {
            this.f58035d.mo24022a(this);
            return;
        }
        C18037f c18037f = null;
        int i10 = 0;
        for (C18037f c18037f2 : arrayList) {
            if (!(c18037f2 instanceof C18038g)) {
                i10++;
                c18037f = c18037f2;
            }
        }
        if (c18037f != null && i10 == 1 && c18037f.f58041j) {
            C18038g c18038g = this.f58040i;
            if (c18038g != null) {
                if (!c18038g.f58041j) {
                    return;
                } else {
                    this.f58037f = this.f58039h * c18038g.f58038g;
                }
            }
            mo24039d(c18037f.f58038g + this.f58037f);
        }
        AbstractC18047p abstractC18047p2 = this.f58032a;
        if (abstractC18047p2 != null) {
            abstractC18047p2.mo24022a(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m24037b(AbstractC18047p abstractC18047p) {
        this.f58042k.add(abstractC18047p);
        if (this.f58041j) {
            abstractC18047p.mo24022a(abstractC18047p);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m24038c() {
        this.f58043l.clear();
        this.f58042k.clear();
        this.f58041j = false;
        this.f58038g = 0;
        this.f58034c = false;
        this.f58033b = false;
    }

    /* JADX INFO: renamed from: d */
    public void mo24039d(int i10) {
        if (this.f58041j) {
            return;
        }
        this.f58041j = true;
        this.f58038g = i10;
        for (InterfaceC18035d interfaceC18035d : this.f58042k) {
            interfaceC18035d.mo24022a(interfaceC18035d);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f58035d.f58060b.f37015l0);
        sb2.append(":");
        sb2.append(this.f58036e);
        sb2.append("(");
        sb2.append(this.f58041j ? Integer.valueOf(this.f58038g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f58043l.size());
        sb2.append(":d=");
        sb2.append(this.f58042k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
