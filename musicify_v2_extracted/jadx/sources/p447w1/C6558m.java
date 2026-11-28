package p447w1;

import U0.d;
import java.util.Comparator;

/* JADX INFO: renamed from: w1.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6558m implements Comparator<y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C6558m f80146a = new C6558m();

    @Override // java.util.Comparator
    public final int compare(y yVar, y yVar2) {
        d dVarH = yVar.h();
        d dVarH2 = yVar2.h();
        int iCompare = Float.compare(dVarH2.f21747c, dVarH.f21747c);
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Float.compare(dVarH.f21746b, dVarH2.f21746b);
        if (iCompare2 != 0) {
            return iCompare2;
        }
        int iCompare3 = Float.compare(dVarH.f21748d, dVarH2.f21748d);
        return iCompare3 != 0 ? iCompare3 : Float.compare(dVarH2.f21745a, dVarH.f21745a);
    }
}
