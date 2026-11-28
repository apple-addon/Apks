package p610e0;

import android.view.textclassifier.TextClassification;
import p195J3.C2533x;

/* JADX INFO: renamed from: e0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18223h extends AbstractC18217b {

    /* JADX INFO: renamed from: b */
    public final TextClassification f58589b;

    /* JADX INFO: renamed from: c */
    public final int f58590c;

    public C18223h(Object obj, TextClassification textClassification, int i10) {
        super(obj);
        this.f58589b = textClassification;
        this.f58590c = i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextContextMenuRemoteActionItem(key=");
        sb2.append(this.f58577a);
        sb2.append(", textClassification=");
        sb2.append(this.f58589b);
        sb2.append(", index=");
        return C2533x.m4043d(sb2, this.f58590c, ')');
    }
}
