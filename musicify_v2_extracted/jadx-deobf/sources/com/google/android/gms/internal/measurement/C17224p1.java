package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17224p1 implements InterfaceC17282x3 {

    /* JADX INFO: renamed from: a */
    public static final C17224p1 f55284a = new C17224p1();

    @Override // com.google.android.gms.internal.measurement.InterfaceC17282x3
    /* JADX INFO: renamed from: l */
    public final boolean mo20738l(int i10) {
        C17210n1.b bVar;
        switch (i10) {
            case 0:
                bVar = C17210n1.b.UNKNOWN_MATCH_TYPE;
                break;
            case 1:
                bVar = C17210n1.b.REGEXP;
                break;
            case 2:
                bVar = C17210n1.b.BEGINS_WITH;
                break;
            case 3:
                bVar = C17210n1.b.ENDS_WITH;
                break;
            case 4:
                bVar = C17210n1.b.PARTIAL;
                break;
            case 5:
                bVar = C17210n1.b.EXACT;
                break;
            case 6:
                bVar = C17210n1.b.IN_LIST;
                break;
            default:
                bVar = null;
                break;
        }
        return bVar != null;
    }
}
