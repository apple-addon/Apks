package p002A1;

import android.text.Layout;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: A1.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0015B {

    /* JADX INFO: renamed from: a */
    public static final Layout.Alignment f76a;

    /* JADX INFO: renamed from: b */
    public static final Layout.Alignment f77b;

    static {
        Layout.Alignment[] alignmentArrValues = Layout.Alignment.values();
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        Layout.Alignment alignment2 = alignment;
        for (Layout.Alignment alignment3 : alignmentArrValues) {
            if (C19981l.m26521c(alignment3.name(), "ALIGN_LEFT")) {
                alignment = alignment3;
            } else if (C19981l.m26521c(alignment3.name(), "ALIGN_RIGHT")) {
                alignment2 = alignment3;
            }
        }
        f76a = alignment;
        f77b = alignment2;
    }
}
