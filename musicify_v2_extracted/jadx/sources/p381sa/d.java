package p381sa;

import Ei.InterfaceC1072e;
import Jd.b;
import Jd.c;
import L3.p;
import Od.v;
import Ui.g;
import android.content.Context;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p234l1.a;
import p291o1.C5577n;
import p291o1.E;
import p291o1.H0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f75504b;

    public d(int i10) {
        this.f75503a = i10;
        switch (i10) {
            case 2:
                break;
            case 3:
                this.f75504b = new H0(C5577n.f66786a);
                break;
            default:
                this.f75504b = new ArrayList();
                break;
        }
    }

    public void a(E e10) {
        if (!e10.b()) {
            a.b("DepthSortedSet.add called on an unattached node");
        }
        ((H0) this.f75504b).add(e10);
    }

    public Pair b() {
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < ((ArrayList) this.f75504b).size()) {
            int i13 = i10 + 1;
            byte bByteValue = ((Number) ((ArrayList) this.f75504b).get(i10)).byteValue();
            i11 |= ((byte) (bByteValue & 127)) << i12;
            if (((byte) (bByteValue & (-128))) != -128) {
                return new Pair(Integer.valueOf(i11), Integer.valueOf(i13));
            }
            i12 += 7;
            if (i12 > 63) {
                throw new RuntimeException("Malformed Protobuf");
            }
            i10 = i13;
        }
        return new Pair(Integer.valueOf(i11), Integer.valueOf(i10));
    }

    public boolean c(E e10) {
        if (!e10.b()) {
            a.b("DepthSortedSet.remove called on an unattached node");
        }
        return ((H0) this.f75504b).remove(e10);
    }

    public InterfaceC1072e d(g gVar) {
        p pVar = (p) this.f75504b;
        if (pVar != null) {
            return pVar.a(gVar);
        }
        l.m("resolver");
        throw null;
    }

    @Override // Zh.a
    public Object get() {
        return new v(Integer.valueOf(v.f15048d).intValue(), (Context) ((c) this.f75504b).f9321a, "com.google.android.datatransport.events");
    }

    public String toString() {
        switch (this.f75503a) {
            case 3:
                return ((H0) this.f75504b).toString();
            default:
                return super.toString();
        }
    }

    public d(c cVar) {
        this.f75503a = 1;
        this.f75504b = cVar;
    }
}
