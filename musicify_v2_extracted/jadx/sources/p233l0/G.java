package p233l0;

import E1.C1058q;
import G1.b;
import G1.c;
import android.os.LocaleList;
import android.view.inputmethod.EditorInfo;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.l;
import p007a5.f;
import p007a5.g;
import p007a5.h;
import p042bi.o;
import p042bi.p;
import p104ee.m;
import p104ee.n;
import p192j0.d;
import p507z1.W;
import p508z2.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G {
    public static final void a(EditorInfo editorInfo, CharSequence charSequence, long j10, C1058q c1058q, String[] strArr) {
        int i10;
        int i11;
        int i12 = c1058q.f3152e;
        boolean z10 = c1058q.f3148a;
        if (i12 == 1) {
            i10 = z10 ? 6 : 0;
        } else if (i12 == 0) {
            i10 = 1;
        } else if (i12 == 2) {
            i10 = 2;
        } else if (i12 == 6) {
            i10 = 5;
        } else if (i12 == 5) {
            i10 = 7;
        } else if (i12 == 3) {
            i10 = 3;
        } else if (i12 == 4) {
            i10 = 4;
        } else {
            if (i12 != 7) {
                throw new IllegalStateException("invalid ImeAction");
            }
        }
        editorInfo.imeOptions = i10;
        c cVar = c.f4537c;
        c cVar2 = c1058q.f3153f;
        if (l.c(cVar2, cVar)) {
            editorInfo.hintLocales = null;
        } else {
            ArrayList arrayList = new ArrayList(p.A(cVar2, 10));
            Iterator<b> it = cVar2.f4538a.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().f4536a);
            }
            Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
            editorInfo.hintLocales = new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
        }
        int i13 = c1058q.f3151d;
        if (i13 == 1) {
            i11 = 1;
        } else if (i13 == 2) {
            editorInfo.imeOptions |= Integer.MIN_VALUE;
            i11 = 1;
        } else if (i13 == 3) {
            i11 = 2;
        } else if (i13 == 4) {
            i11 = 3;
        } else if (i13 == 5) {
            i11 = 17;
        } else if (i13 == 6) {
            i11 = 33;
        } else if (i13 == 7) {
            i11 = 129;
        } else if (i13 == 8) {
            i11 = 18;
        } else {
            if (i13 != 9) {
                throw new IllegalStateException("Invalid Keyboard Type");
            }
            i11 = 8194;
        }
        editorInfo.inputType = i11;
        if (!z10 && (i11 & 1) == 1) {
            editorInfo.inputType = i11 | 131072;
            if (c1058q.f3152e == 1) {
                editorInfo.imeOptions |= C.BUFFER_FLAG_ENCRYPTED;
            }
        }
        int i14 = editorInfo.inputType;
        if ((i14 & 1) == 1) {
            int i15 = c1058q.f3149b;
            if (i15 == 1) {
                editorInfo.inputType = i14 | 4096;
            } else if (i15 == 2) {
                editorInfo.inputType = i14 | C.ROLE_FLAG_EASY_TO_READ;
            } else if (i15 == 3) {
                editorInfo.inputType = i14 | C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            if (c1058q.f3150c) {
                editorInfo.inputType |= 32768;
            }
        }
        int i16 = W.f86328c;
        editorInfo.initialSelStart = (int) (j10 >> 32);
        editorInfo.initialSelEnd = (int) (j10 & 4294967295L);
        editorInfo.setInitialSurroundingSubText(charSequence, 0);
        if (strArr != null) {
            editorInfo.contentMimeTypes = strArr;
        }
        editorInfo.imeOptions |= 33554432;
        if (!d.f59979a || i13 == 7 || i13 == 8) {
            a.a(editorInfo, false);
            return;
        }
        a.a(editorInfo, true);
        editorInfo.setSupportedHandwritingGestures(o.t(f.a(), p104ee.l.b(), g.a(), h.a(), m.b(), n.b(), p104ee.o.a()));
        editorInfo.setSupportedHandwritingGesturePreviews(p042bi.n.q0(new Class[]{f.a(), p104ee.l.b(), g.a(), h.a()}));
    }
}
