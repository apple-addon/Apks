package p613e3;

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
import p024B2.C0224d;
import p112F3.C1255m;
import p295O1.C4302p;
import p520Z2.C8144o1;
import p632f3.C18385c;
import p743l3.C20121b;
import p743l3.C20122c;
import p743l3.C20125f;
import p759m3.C20571c;
import p759m3.C20572d;
import p759m3.InterfaceC20569a;

/* JADX INFO: renamed from: e3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18235d {
    /* JADX INFO: renamed from: a */
    public static final void m24249a(RemoteViews remoteViews, C8144o1 c8144o1, int i10, String str, C20125f c20125f, int i11, int i12) {
        Layout.Alignment alignment;
        int i13;
        if (i11 != Integer.MAX_VALUE) {
            remoteViews.setInt(i10, "setMaxLines", i11);
        }
        if (c20125f == null) {
            remoteViews.setTextViewText(i10, str);
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        int length = spannableString.length();
        C4302p c4302p = c20125f.f65042b;
        if (c4302p != null) {
            long j10 = c4302p.f14593a;
            if (!C4302p.m6501d(j10)) {
                throw new IllegalArgumentException("Only Sp is currently supported for font sizes");
            }
            remoteViews.setTextViewTextSize(i10, 2, C4302p.m6500c(j10));
        }
        ArrayList arrayList = new ArrayList();
        Context context = c8144o1.f28234a;
        C20121b c20121b = c20125f.f65043c;
        if (c20121b != null) {
            int i14 = c20121b.f65032a;
            if (i14 == 700) {
                i13 = R.style.Glance_AppWidget_TextAppearance_Bold;
            } else {
                i13 = i14 == 500 ? R.style.Glance_AppWidget_TextAppearance_Medium : R.style.Glance_AppWidget_TextAppearance_Normal;
            }
            arrayList.add(new TextAppearanceSpan(context, i13));
        }
        C20122c c20122c = c20125f.f65044d;
        if (c20122c != null) {
            int i15 = Build.VERSION.SDK_INT;
            int i16 = 5;
            int i17 = c20122c.f65033a;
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
                    boolean z10 = c8144o1.f28236c;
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
        InterfaceC20569a interfaceC20569a = c20125f.f65041a;
        if (interfaceC20569a instanceof C20571c) {
            remoteViews.setTextColor(i10, C1255m.m2187L(((C20571c) interfaceC20569a).f66733a));
            return;
        }
        if (interfaceC20569a instanceof C20572d) {
            if (Build.VERSION.SDK_INT >= 31) {
                C0224d.m458g(remoteViews, i10, "setTextColor", ((C20572d) interfaceC20569a).f66734a);
                return;
            } else {
                remoteViews.setTextColor(i10, C1255m.m2187L(C1255m.m2189c(context.getColor(((C20572d) interfaceC20569a).f66734a))));
                return;
            }
        }
        if (!(interfaceC20569a instanceof C18385c)) {
            Objects.toString(interfaceC20569a);
        } else if (Build.VERSION.SDK_INT < 31) {
            remoteViews.setTextColor(i10, C1255m.m2187L(((C18385c) interfaceC20569a).mo24551a(context)));
        } else {
            C18385c c18385c = (C18385c) interfaceC20569a;
            C0224d.m457f(remoteViews, i10, "setTextColor", C1255m.m2187L(c18385c.f59411a), C1255m.m2187L(c18385c.f59412b));
        }
    }
}
