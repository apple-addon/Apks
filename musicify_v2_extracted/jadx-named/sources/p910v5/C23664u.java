package p910v5;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.player.fragment.C13797p0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import p000A.C0004e;
import p118F9.C1357c;

/* JADX INFO: renamed from: v5.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C23664u extends AbstractC23659p {

    /* JADX INFO: renamed from: g0 */
    public int f79136g0;

    /* JADX INFO: renamed from: j0 */
    public AbstractC23659p[] f79139j0;

    /* JADX INFO: renamed from: e0 */
    public ArrayList<AbstractC23659p> f79134e0 = new ArrayList<>();

    /* JADX INFO: renamed from: f0 */
    public boolean f79135f0 = true;

    /* JADX INFO: renamed from: h0 */
    public boolean f79137h0 = false;

    /* JADX INFO: renamed from: i0 */
    public int f79138i0 = 0;

    /* JADX INFO: renamed from: v5.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C23662s {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC23659p f79140a;

        public a(AbstractC23659p abstractC23659p) {
            this.f79140a = abstractC23659p;
        }

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: e */
        public final void mo17323e(AbstractC23659p abstractC23659p) {
            this.f79140a.mo30008B();
            abstractC23659p.mo30032y(this);
        }
    }

    /* JADX INFO: renamed from: v5.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends C23662s {

        /* JADX INFO: renamed from: a */
        public C23664u f79141a;

        @Override // p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: e */
        public final void mo17323e(AbstractC23659p abstractC23659p) {
            C23664u c23664u = this.f79141a;
            int i10 = c23664u.f79136g0 - 1;
            c23664u.f79136g0 = i10;
            if (i10 == 0) {
                c23664u.f79137h0 = false;
                c23664u.m30025n();
            }
            abstractC23659p.mo30032y(this);
        }

        @Override // p910v5.C23662s, p910v5.AbstractC23659p.d
        /* JADX INFO: renamed from: f */
        public final void mo17324f(AbstractC23659p abstractC23659p) {
            C23664u c23664u = this.f79141a;
            if (c23664u.f79137h0) {
                return;
            }
            c23664u.m30015I();
            c23664u.f79137h0 = true;
        }
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: A */
    public final void mo30007A(View view) {
        super.mo30007A(view);
        AbstractC23659p[] abstractC23659pArr = this.f79139j0;
        this.f79139j0 = null;
        if (abstractC23659pArr == null) {
            abstractC23659pArr = new AbstractC23659p[this.f79134e0.size()];
        }
        AbstractC23659p[] abstractC23659pArr2 = (AbstractC23659p[]) this.f79134e0.toArray(abstractC23659pArr);
        int size = this.f79134e0.size();
        for (int i10 = 0; i10 < size; i10++) {
            abstractC23659pArr2[i10].mo30007A(view);
        }
        Arrays.fill(abstractC23659pArr2, (Object) null);
        this.f79139j0 = abstractC23659pArr2;
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: B */
    public final void mo30008B() {
        if (this.f79134e0.isEmpty()) {
            m30015I();
            m30025n();
            return;
        }
        b bVar = new b();
        bVar.f79141a = this;
        Iterator<AbstractC23659p> it = this.f79134e0.iterator();
        while (it.hasNext()) {
            it.next().m30017a(bVar);
        }
        this.f79136g0 = this.f79134e0.size();
        if (this.f79135f0) {
            Iterator<AbstractC23659p> it2 = this.f79134e0.iterator();
            while (it2.hasNext()) {
                it2.next().mo30008B();
            }
            return;
        }
        for (int i10 = 1; i10 < this.f79134e0.size(); i10++) {
            this.f79134e0.get(i10 - 1).m30017a(new a(this.f79134e0.get(i10)));
        }
        AbstractC23659p abstractC23659p = this.f79134e0.get(0);
        if (abstractC23659p != null) {
            abstractC23659p.mo30008B();
        }
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: D */
    public final void mo30010D(AbstractC23659p.c cVar) {
        this.f79098Y = cVar;
        this.f79138i0 |= 8;
        int size = this.f79134e0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f79134e0.get(i10).mo30010D(cVar);
        }
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: F */
    public final void mo30012F(AbstractC23659p.a aVar) {
        super.mo30012F(aVar);
        this.f79138i0 |= 4;
        if (this.f79134e0 != null) {
            for (int i10 = 0; i10 < this.f79134e0.size(); i10++) {
                this.f79134e0.get(i10).mo30012F(aVar);
            }
        }
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: G */
    public final void mo30013G() {
        this.f79138i0 |= 2;
        int size = this.f79134e0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f79134e0.get(i10).mo30013G();
        }
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: H */
    public final void mo30014H(long j10) {
        this.f79101b = j10;
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: J */
    public final String mo30016J(String str) {
        String strMo30016J = super.mo30016J(str);
        for (int i10 = 0; i10 < this.f79134e0.size(); i10++) {
            StringBuilder sbM32e = C0004e.m32e(strMo30016J, "\n");
            sbM32e.append(this.f79134e0.get(i10).mo30016J(str + "  "));
            strMo30016J = sbM32e.toString();
        }
        return strMo30016J;
    }

    /* JADX INFO: renamed from: K */
    public final void m30038K(C13797p0 c13797p0) {
        super.m30017a(c13797p0);
    }

    /* JADX INFO: renamed from: M */
    public final void m30039M(AbstractC23659p abstractC23659p) {
        this.f79134e0.add(abstractC23659p);
        abstractC23659p.f79109k = this;
        long j10 = this.f79102c;
        if (j10 >= 0) {
            abstractC23659p.mo30009C(j10);
        }
        if ((this.f79138i0 & 1) != 0) {
            abstractC23659p.mo30011E(this.f79103d);
        }
        if ((this.f79138i0 & 2) != 0) {
            abstractC23659p.mo30013G();
        }
        if ((this.f79138i0 & 4) != 0) {
            abstractC23659p.mo30012F(this.f79099Z);
        }
        if ((this.f79138i0 & 8) != 0) {
            abstractC23659p.mo30010D(this.f79098Y);
        }
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public final void mo30009C(long j10) {
        ArrayList<AbstractC23659p> arrayList;
        this.f79102c = j10;
        if (j10 < 0 || (arrayList = this.f79134e0) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f79134e0.get(i10).mo30009C(j10);
        }
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final void mo30011E(TimeInterpolator timeInterpolator) {
        this.f79138i0 |= 1;
        ArrayList<AbstractC23659p> arrayList = this.f79134e0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f79134e0.get(i10).mo30011E(timeInterpolator);
            }
        }
        this.f79103d = timeInterpolator;
    }

    /* JADX INFO: renamed from: P */
    public final void m30042P(int i10) {
        if (i10 == 0) {
            this.f79135f0 = true;
        } else {
            if (i10 != 1) {
                throw new AndroidRuntimeException(C1357c.m2282a(i10, "Invalid parameter for TransitionSet ordering: "));
            }
            this.f79135f0 = false;
        }
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: b */
    public final void mo30018b(View view) {
        for (int i10 = 0; i10 < this.f79134e0.size(); i10++) {
            this.f79134e0.get(i10).mo30018b(view);
        }
        this.f79105f.add(view);
    }

    @Override // p910v5.AbstractC23659p
    public final void cancel() {
        super.cancel();
        AbstractC23659p[] abstractC23659pArr = this.f79139j0;
        this.f79139j0 = null;
        if (abstractC23659pArr == null) {
            abstractC23659pArr = new AbstractC23659p[this.f79134e0.size()];
        }
        AbstractC23659p[] abstractC23659pArr2 = (AbstractC23659p[]) this.f79134e0.toArray(abstractC23659pArr);
        int size = this.f79134e0.size();
        for (int i10 = 0; i10 < size; i10++) {
            abstractC23659pArr2[i10].cancel();
        }
        Arrays.fill(abstractC23659pArr2, (Object) null);
        this.f79139j0 = abstractC23659pArr2;
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: e */
    public final void mo25121e(C23665v c23665v) {
        if (m30029v(c23665v.f79143b)) {
            for (AbstractC23659p abstractC23659p : this.f79134e0) {
                if (abstractC23659p.m30029v(c23665v.f79143b)) {
                    abstractC23659p.mo25121e(c23665v);
                    c23665v.f79144c.add(abstractC23659p);
                }
            }
        }
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: g */
    public final void mo30020g(C23665v c23665v) {
        int size = this.f79134e0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f79134e0.get(i10).mo30020g(c23665v);
        }
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: h */
    public final void mo25122h(C23665v c23665v) {
        if (m30029v(c23665v.f79143b)) {
            for (AbstractC23659p abstractC23659p : this.f79134e0) {
                if (abstractC23659p.m30029v(c23665v.f79143b)) {
                    abstractC23659p.mo25122h(c23665v);
                    c23665v.f79144c.add(abstractC23659p);
                }
            }
        }
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: k */
    public final AbstractC23659p clone() {
        C23664u c23664u = (C23664u) super.clone();
        c23664u.f79134e0 = new ArrayList<>();
        int size = this.f79134e0.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC23659p abstractC23659pClone = this.f79134e0.get(i10).clone();
            c23664u.f79134e0.add(abstractC23659pClone);
            abstractC23659pClone.f79109k = c23664u;
        }
        return c23664u;
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: m */
    public final void mo30024m(ViewGroup viewGroup, C23666w c23666w, C23666w c23666w2, ArrayList<C23665v> arrayList, ArrayList<C23665v> arrayList2) {
        long j10 = this.f79101b;
        int size = this.f79134e0.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC23659p abstractC23659p = this.f79134e0.get(i10);
            if (j10 > 0 && (this.f79135f0 || i10 == 0)) {
                long j11 = abstractC23659p.f79101b;
                if (j11 > 0) {
                    abstractC23659p.mo30014H(j11 + j10);
                } else {
                    abstractC23659p.mo30014H(j10);
                }
            }
            abstractC23659p.mo30024m(viewGroup, c23666w, c23666w2, arrayList, arrayList2);
        }
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: x */
    public final void mo30031x(ViewGroup viewGroup) {
        super.mo30031x(viewGroup);
        int size = this.f79134e0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f79134e0.get(i10).mo30031x(viewGroup);
        }
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: y */
    public final AbstractC23659p mo30032y(AbstractC23659p.d dVar) {
        super.mo30032y(dVar);
        return this;
    }

    @Override // p910v5.AbstractC23659p
    /* JADX INFO: renamed from: z */
    public final void mo30033z(View view) {
        for (int i10 = 0; i10 < this.f79134e0.size(); i10++) {
            this.f79134e0.get(i10).mo30033z(view);
        }
        this.f79105f.remove(view);
    }
}
