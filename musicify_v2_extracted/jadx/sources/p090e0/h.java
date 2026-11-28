package p090e0;

import J3.C1366x;
import android.view.textclassifier.TextClassification;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextClassification f57076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f57077c;

    public h(Object obj, TextClassification textClassification, int i10) {
        super(obj);
        this.f57076b = textClassification;
        this.f57077c = i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextContextMenuRemoteActionItem(key=");
        sb2.append(this.f57064a);
        sb2.append(", textClassification=");
        sb2.append(this.f57076b);
        sb2.append(", index=");
        return C1366x.d(sb2, this.f57077c, ')');
    }
}
