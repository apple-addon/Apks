package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4666p1 implements InterfaceC4723x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4666p1 f53840a = new C4666p1();

    @Override // com.google.android.gms.internal.measurement.InterfaceC4723x3
    public final boolean l(int i10) {
        C4652n1.b bVar;
        switch (i10) {
            case 0:
                bVar = C4652n1.b.UNKNOWN_MATCH_TYPE;
                break;
            case 1:
                bVar = C4652n1.b.REGEXP;
                break;
            case 2:
                bVar = C4652n1.b.BEGINS_WITH;
                break;
            case 3:
                bVar = C4652n1.b.ENDS_WITH;
                break;
            case 4:
                bVar = C4652n1.b.PARTIAL;
                break;
            case 5:
                bVar = C4652n1.b.EXACT;
                break;
            case 6:
                bVar = C4652n1.b.IN_LIST;
                break;
            default:
                bVar = null;
                break;
        }
        return bVar != null;
    }
}
