package p090e0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends p090e0.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.view.textclassifier.TextClassification f57076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f57077c;

    public h(java.lang.Object r1, android.view.textclassifier.TextClassification r2, int r3) {
            r0 = this;
            r0.<init>(r1)
            r0.f57076b = r2
            r0.f57077c = r3
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextContextMenuRemoteActionItem(key="
            r0.<init>(r1)
            java.lang.Object r1 = r2.f57064a
            r0.append(r1)
            java.lang.String r1 = ", textClassification="
            r0.append(r1)
            android.view.textclassifier.TextClassification r1 = r2.f57076b
            r0.append(r1)
            java.lang.String r1 = ", index="
            r0.append(r1)
            int r2 = r2.f57077c
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
