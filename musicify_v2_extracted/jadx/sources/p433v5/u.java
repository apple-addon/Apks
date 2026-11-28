package p433v5;

import A.e;
import F9.c;
import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.player.fragment.p0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class u extends p {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f77379g0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public p[] f77382j0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public ArrayList<p> f77377e0 = new ArrayList<>();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f77378f0 = true;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f77380h0 = false;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f77381i0 = 0;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p f77383a;

        public a(p pVar) {
            this.f77383a = pVar;
        }

        @Override // v5.p.d
        public final void e(p pVar) {
            this.f77383a.B();
            pVar.y(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public u f77384a;

        @Override // v5.p.d
        public final void e(p pVar) {
            u uVar = this.f77384a;
            int i10 = uVar.f77379g0 - 1;
            uVar.f77379g0 = i10;
            if (i10 == 0) {
                uVar.f77380h0 = false;
                uVar.n();
            }
            pVar.y(this);
        }

        @Override // p433v5.s, v5.p.d
        public final void f(p pVar) {
            u uVar = this.f77384a;
            if (uVar.f77380h0) {
                return;
            }
            uVar.I();
            uVar.f77380h0 = true;
        }
    }

    @Override // p433v5.p
    public final void A(View view) {
        super.A(view);
        p[] pVarArr = this.f77382j0;
        this.f77382j0 = null;
        if (pVarArr == null) {
            pVarArr = new p[this.f77377e0.size()];
        }
        p[] pVarArr2 = (p[]) this.f77377e0.toArray(pVarArr);
        int size = this.f77377e0.size();
        for (int i10 = 0; i10 < size; i10++) {
            pVarArr2[i10].A(view);
        }
        Arrays.fill(pVarArr2, (Object) null);
        this.f77382j0 = pVarArr2;
    }

    @Override // p433v5.p
    public final void B() {
        if (this.f77377e0.isEmpty()) {
            I();
            n();
            return;
        }
        b bVar = new b();
        bVar.f77384a = this;
        Iterator<p> it = this.f77377e0.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        this.f77379g0 = this.f77377e0.size();
        if (this.f77378f0) {
            Iterator<p> it2 = this.f77377e0.iterator();
            while (it2.hasNext()) {
                it2.next().B();
            }
            return;
        }
        for (int i10 = 1; i10 < this.f77377e0.size(); i10++) {
            this.f77377e0.get(i10 - 1).a(new a(this.f77377e0.get(i10)));
        }
        p pVar = this.f77377e0.get(0);
        if (pVar != null) {
            pVar.B();
        }
    }

    @Override // p433v5.p
    public final void D(p.c cVar) {
        this.f77342Y = cVar;
        this.f77381i0 |= 8;
        int size = this.f77377e0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f77377e0.get(i10).D(cVar);
        }
    }

    @Override // p433v5.p
    public final void F(p.a aVar) {
        super.F(aVar);
        this.f77381i0 |= 4;
        if (this.f77377e0 != null) {
            for (int i10 = 0; i10 < this.f77377e0.size(); i10++) {
                this.f77377e0.get(i10).F(aVar);
            }
        }
    }

    @Override // p433v5.p
    public final void G() {
        this.f77381i0 |= 2;
        int size = this.f77377e0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f77377e0.get(i10).G();
        }
    }

    @Override // p433v5.p
    public final void H(long j10) {
        this.f77345b = j10;
    }

    @Override // p433v5.p
    public final String J(String str) {
        String strJ = super.J(str);
        for (int i10 = 0; i10 < this.f77377e0.size(); i10++) {
            StringBuilder sbE = e.e(strJ, "\n");
            sbE.append(this.f77377e0.get(i10).J(str + "  "));
            strJ = sbE.toString();
        }
        return strJ;
    }

    public final void K(p0 p0Var) {
        super.a(p0Var);
    }

    public final void M(p pVar) {
        this.f77377e0.add(pVar);
        pVar.f77353k = this;
        long j10 = this.f77346c;
        if (j10 >= 0) {
            pVar.C(j10);
        }
        if ((this.f77381i0 & 1) != 0) {
            pVar.E(this.f77347d);
        }
        if ((this.f77381i0 & 2) != 0) {
            pVar.G();
        }
        if ((this.f77381i0 & 4) != 0) {
            pVar.F(this.f77343Z);
        }
        if ((this.f77381i0 & 8) != 0) {
            pVar.D(this.f77342Y);
        }
    }

    @Override // p433v5.p
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public final void C(long j10) {
        ArrayList<p> arrayList;
        this.f77346c = j10;
        if (j10 < 0 || (arrayList = this.f77377e0) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f77377e0.get(i10).C(j10);
        }
    }

    @Override // p433v5.p
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final void E(TimeInterpolator timeInterpolator) {
        this.f77381i0 |= 1;
        ArrayList<p> arrayList = this.f77377e0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f77377e0.get(i10).E(timeInterpolator);
            }
        }
        this.f77347d = timeInterpolator;
    }

    public final void P(int i10) {
        if (i10 == 0) {
            this.f77378f0 = true;
        } else {
            if (i10 != 1) {
                throw new AndroidRuntimeException(c.a(i10, "Invalid parameter for TransitionSet ordering: "));
            }
            this.f77378f0 = false;
        }
    }

    @Override // p433v5.p
    public final void b(View view) {
        for (int i10 = 0; i10 < this.f77377e0.size(); i10++) {
            this.f77377e0.get(i10).b(view);
        }
        this.f77349f.add(view);
    }

    @Override // p433v5.p
    public final void cancel() {
        super.cancel();
        p[] pVarArr = this.f77382j0;
        this.f77382j0 = null;
        if (pVarArr == null) {
            pVarArr = new p[this.f77377e0.size()];
        }
        p[] pVarArr2 = (p[]) this.f77377e0.toArray(pVarArr);
        int size = this.f77377e0.size();
        for (int i10 = 0; i10 < size; i10++) {
            pVarArr2[i10].cancel();
        }
        Arrays.fill(pVarArr2, (Object) null);
        this.f77382j0 = pVarArr2;
    }

    @Override // p433v5.p
    public final void e(v vVar) {
        if (v(vVar.f77386b)) {
            for (p pVar : this.f77377e0) {
                if (pVar.v(vVar.f77386b)) {
                    pVar.e(vVar);
                    vVar.f77387c.add(pVar);
                }
            }
        }
    }

    @Override // p433v5.p
    public final void g(v vVar) {
        int size = this.f77377e0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f77377e0.get(i10).g(vVar);
        }
    }

    @Override // p433v5.p
    public final void h(v vVar) {
        if (v(vVar.f77386b)) {
            for (p pVar : this.f77377e0) {
                if (pVar.v(vVar.f77386b)) {
                    pVar.h(vVar);
                    vVar.f77387c.add(pVar);
                }
            }
        }
    }

    @Override // p433v5.p
    /* JADX INFO: renamed from: k */
    public final p clone() {
        u uVar = (u) super.clone();
        uVar.f77377e0 = new ArrayList<>();
        int size = this.f77377e0.size();
        for (int i10 = 0; i10 < size; i10++) {
            p pVarClone = this.f77377e0.get(i10).clone();
            uVar.f77377e0.add(pVarClone);
            pVarClone.f77353k = uVar;
        }
        return uVar;
    }

    @Override // p433v5.p
    public final void m(ViewGroup viewGroup, w wVar, w wVar2, ArrayList<v> arrayList, ArrayList<v> arrayList2) {
        long j10 = this.f77345b;
        int size = this.f77377e0.size();
        for (int i10 = 0; i10 < size; i10++) {
            p pVar = this.f77377e0.get(i10);
            if (j10 > 0 && (this.f77378f0 || i10 == 0)) {
                long j11 = pVar.f77345b;
                if (j11 > 0) {
                    pVar.H(j11 + j10);
                } else {
                    pVar.H(j10);
                }
            }
            pVar.m(viewGroup, wVar, wVar2, arrayList, arrayList2);
        }
    }

    @Override // p433v5.p
    public final void x(ViewGroup viewGroup) {
        super.x(viewGroup);
        int size = this.f77377e0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f77377e0.get(i10).x(viewGroup);
        }
    }

    @Override // p433v5.p
    public final p y(p.d dVar) {
        super.y(dVar);
        return this;
    }

    @Override // p433v5.p
    public final void z(View view) {
        for (int i10 = 0; i10 < this.f77377e0.size(); i10++) {
            this.f77377e0.get(i10).z(view);
        }
        this.f77349f.remove(view);
    }
}
