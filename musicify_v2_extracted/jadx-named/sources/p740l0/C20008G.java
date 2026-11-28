package p740l0;

import android.os.LocaleList;
import android.view.inputmethod.EditorInfo;
import bi.C10075n;
import bi.C10076o;
import bi.C10077p;
import com.google.android.exoplayer2.C16311C;
import ee.C18291l;
import ee.C18292m;
import ee.C18293n;
import ee.C18294o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.C19981l;
import p089E1.C0982q;
import p131G1.C1482b;
import p131G1.C1483c;
import p544a5.C8414f;
import p544a5.C8415g;
import p544a5.C8416h;
import p702j0.C19257d;
import p985z1.C25664W;
import p986z2.C25696a;

/* JADX INFO: renamed from: l0.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20008G {
    /* JADX INFO: renamed from: a */
    public static final void m26549a(EditorInfo editorInfo, CharSequence charSequence, long j10, C0982q c0982q, String[] strArr) {
        int i10;
        int i11;
        int i12 = c0982q.f3157e;
        boolean z10 = c0982q.f3153a;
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
        C1483c c1483c = C1483c.f4557c;
        C1483c c1483c2 = c0982q.f3158f;
        if (C19981l.m26521c(c1483c2, c1483c)) {
            editorInfo.hintLocales = null;
        } else {
            ArrayList arrayList = new ArrayList(C10077p.m14397A(c1483c2, 10));
            Iterator<C1482b> it = c1483c2.f4558a.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().f4556a);
            }
            Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
            editorInfo.hintLocales = new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
        }
        int i13 = c0982q.f3156d;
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
            if (c0982q.f3157e == 1) {
                editorInfo.imeOptions |= C16311C.BUFFER_FLAG_ENCRYPTED;
            }
        }
        int i14 = editorInfo.inputType;
        if ((i14 & 1) == 1) {
            int i15 = c0982q.f3154b;
            if (i15 == 1) {
                editorInfo.inputType = i14 | 4096;
            } else if (i15 == 2) {
                editorInfo.inputType = i14 | C16311C.ROLE_FLAG_EASY_TO_READ;
            } else if (i15 == 3) {
                editorInfo.inputType = i14 | C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            if (c0982q.f3155c) {
                editorInfo.inputType |= 32768;
            }
        }
        int i16 = C25664W.f88246c;
        editorInfo.initialSelStart = (int) (j10 >> 32);
        editorInfo.initialSelEnd = (int) (j10 & 4294967295L);
        editorInfo.setInitialSurroundingSubText(charSequence, 0);
        if (strArr != null) {
            editorInfo.contentMimeTypes = strArr;
        }
        editorInfo.imeOptions |= 33554432;
        if (!C19257d.f61549a || i13 == 7 || i13 == 8) {
            C25696a.m32054a(editorInfo, false);
            return;
        }
        C25696a.m32054a(editorInfo, true);
        editorInfo.setSupportedHandwritingGestures(C10076o.m14390t(C8414f.m10915a(), C18291l.m24305b(), C8415g.m10917a(), C8416h.m10919a(), C18292m.m24307b(), C18293n.m24309b(), C18294o.m24310a()));
        editorInfo.setSupportedHandwritingGesturePreviews(C10075n.m14383q0(new Class[]{C8414f.m10915a(), C18291l.m24305b(), C8415g.m10917a(), C8416h.m10919a()}));
    }
}
