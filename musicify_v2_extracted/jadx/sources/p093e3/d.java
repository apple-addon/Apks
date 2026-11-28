package p093e3;

import F3.m;
import O1.p;
import Z2.o1;
import android.content.Context;
import android.os.Build;
import android.text.Layout;
import android.text.ParcelableSpan;
import android.text.SpannableString;
import android.text.style.AlignmentSpan;
import android.text.style.TextAppearanceSpan;
import android.widget.RemoteViews;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import p236l3.b;
import p236l3.c;
import p236l3.f;
import p254m3.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final void a(RemoteViews remoteViews, o1 o1Var, int i10, String str, f fVar, int i11, int i12) {
        Layout.Alignment alignment;
        int i13;
        if (i11 != Integer.MAX_VALUE) {
            remoteViews.setInt(i10, "setMaxLines", i11);
        }
        if (fVar == null) {
            remoteViews.setTextViewText(i10, str);
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        int length = spannableString.length();
        p pVar = fVar.f63418b;
        if (pVar != null) {
            long j10 = pVar.f14410a;
            if (!p.d(j10)) {
                throw new IllegalArgumentException("Only Sp is currently supported for font sizes");
            }
            remoteViews.setTextViewTextSize(i10, 2, p.c(j10));
        }
        ArrayList arrayList = new ArrayList();
        Context context = o1Var.f27841a;
        b bVar = fVar.f63419c;
        if (bVar != null) {
            int i14 = bVar.f63408a;
            if (i14 == 700) {
                i13 = R.style.Glance_AppWidget_TextAppearance_Bold;
            } else {
                i13 = i14 == 500 ? R.style.Glance_AppWidget_TextAppearance_Medium : R.style.Glance_AppWidget_TextAppearance_Normal;
            }
            arrayList.add(new TextAppearanceSpan(context, i13));
        }
        c cVar = fVar.f63420d;
        if (cVar != null) {
            int i15 = Build.VERSION.SDK_INT;
            int i16 = 5;
            int i17 = cVar.f63409a;
            if (i15 >= 31) {
                if (i17 == 3) {
                    i16 = 1;
                } else if (i17 == 1) {
                    i16 = 3;
                } else if (i17 != 2) {
                    i16 = (i17 != 4 && i17 == 5) ? 8388613 : 8388611;
                }
                int i18 = i16 | i12;
                if (i15 < 31) {
                    throw new IllegalArgumentException("setGravity is only available on SDK 31 and higher");
                }
                remoteViews.setInt(i10, "setGravity", i18);
            } else {
                if (i17 == 3) {
                    alignment = Layout.Alignment.ALIGN_CENTER;
                } else {
                    boolean z10 = o1Var.f27843c;
                    if (i17 == 1) {
                        alignment = z10 ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
                    } else if (i17 == 2) {
                        alignment = z10 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
                    } else {
                        alignment = (i17 != 4 && i17 == 5) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
                    }
                }
                arrayList.add(new AlignmentSpan.Standard(alignment));
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            spannableString.setSpan((ParcelableSpan) it.next(), 0, length, 17);
        }
        remoteViews.setTextViewText(i10, spannableString);
        a aVar = fVar.f63417a;
        if (aVar instanceof p254m3.c) {
            remoteViews.setTextColor(i10, m.L(((p254m3.c) aVar).f65082a));
            return;
        }
        if (aVar instanceof p254m3.d) {
            if (Build.VERSION.SDK_INT >= 31) {
                B2.d.g(remoteViews, i10, "setTextColor", ((p254m3.d) aVar).f65083a);
                return;
            } else {
                remoteViews.setTextColor(i10, m.L(m.c(context.getColor(((p254m3.d) aVar).f65083a))));
                return;
            }
        }
        if (!(aVar instanceof p114f3.c)) {
            Objects.toString(aVar);
        } else if (Build.VERSION.SDK_INT < 31) {
            remoteViews.setTextColor(i10, m.L(((p114f3.c) aVar).a(context)));
        } else {
            p114f3.c cVar2 = (p114f3.c) aVar;
            B2.d.f(remoteViews, i10, "setTextColor", m.L(cVar2.f57869a), m.L(cVar2.f57870b));
        }
    }
}
