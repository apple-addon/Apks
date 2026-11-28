package R2;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.KeyEvent;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.emoji2.text.c.d f16442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f16443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final R2.c f16444c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements b<p> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p f16445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.emoji2.text.c.d f16446b;

        public a(p pVar, androidx.emoji2.text.c.d dVar) {
            this.f16445a = pVar;
            this.f16446b = dVar;
        }

        @Override // R2.h.b
        public final boolean a(CharSequence charSequence, int i10, int i11, n nVar) {
            if ((nVar.f16476c & 4) > 0) {
                return true;
            }
            if (this.f16445a == null) {
                this.f16445a = new p(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            this.f16446b.getClass();
            this.f16445a.setSpan(new o(nVar), i10, i11, 33);
            return true;
        }

        @Override // R2.h.b
        public final p getResult() {
            return this.f16445a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
        boolean a(CharSequence charSequence, int i10, int i11, n nVar);

        T getResult();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16451a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final l.a f16452b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public l.a f16453c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public l.a f16454d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f16455e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f16456f;

        public e(l.a aVar) {
            this.f16452b = aVar;
            this.f16453c = aVar;
        }

        public final void a() {
            this.f16451a = 1;
            this.f16453c = this.f16452b;
            this.f16456f = 0;
        }

        public final boolean b() {
            S2.a aVarB = this.f16453c.f16468b.b();
            int iA = aVarB.a(6);
            return !(iA == 0 || aVarB.f19099b.get(iA + aVarB.f19098a) == 0) || this.f16455e == 65039;
        }
    }

    public h(l lVar, androidx.emoji2.text.c.d dVar, R2.c cVar, Set set) {
        this.f16442a = dVar;
        this.f16443b = lVar;
        this.f16444c = cVar;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            c(str, 0, str.length(), 1, true, new d(str));
        }
    }

    public static boolean a(Editable editable, KeyEvent keyEvent, boolean z10) {
        i[] iVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (iVarArr = (i[]) editable.getSpans(selectionStart, selectionEnd, i.class)) != null && iVarArr.length > 0) {
                for (i iVar : iVarArr) {
                    int spanStart = editable.getSpanStart(iVar);
                    int spanEnd = editable.getSpanEnd(iVar);
                    if ((z10 && spanStart == selectionStart) || ((!z10 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean b(CharSequence charSequence, int i10, int i11, n nVar) {
        if ((nVar.f16476c & 3) == 0) {
            R2.c cVar = this.f16444c;
            S2.a aVarB = nVar.b();
            int iA = aVarB.a(8);
            if (iA != 0) {
                aVarB.f19099b.getShort(iA + aVarB.f19098a);
            }
            cVar.getClass();
            ThreadLocal<StringBuilder> threadLocal = R2.c.f16435b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb2 = threadLocal.get();
            sb2.setLength(0);
            while (i10 < i11) {
                sb2.append(charSequence.charAt(i10));
                i10++;
            }
            TextPaint textPaint = cVar.f16436a;
            String string = sb2.toString();
            int i12 = p272n2.c.f65674a;
            boolean zHasGlyph = textPaint.hasGlyph(string);
            int i13 = nVar.f16476c & 4;
            nVar.f16476c = zHasGlyph ? i13 | 2 : i13 | 1;
        }
        return (nVar.f16476c & 3) == 2;
    }

    public final <T> T c(CharSequence charSequence, int i10, int i11, int i12, boolean z10, b<T> bVar) {
        int i13;
        char c10;
        e eVar = new e(this.f16443b.f16465c);
        int iCodePointAt = Character.codePointAt(charSequence, i10);
        boolean zA = true;
        int i14 = 0;
        int iCharCount = i10;
        loop0: while (true) {
            i13 = iCharCount;
            while (true) {
                if (iCharCount < i11 && i14 < i12 && zA) {
                    SparseArray<l.a> sparseArray = eVar.f16453c.f16467a;
                    l.a aVar = sparseArray == null ? null : sparseArray.get(iCodePointAt);
                    if (eVar.f16451a == 2) {
                        if (aVar != null) {
                            eVar.f16453c = aVar;
                            eVar.f16456f++;
                        } else {
                            if (iCodePointAt == 65038) {
                                eVar.a();
                            } else if (iCodePointAt != 65039) {
                                l.a aVar2 = eVar.f16453c;
                                if (aVar2.f16468b != null) {
                                    if (eVar.f16456f != 1) {
                                        eVar.f16454d = aVar2;
                                        eVar.a();
                                    } else if (eVar.b()) {
                                        eVar.f16454d = eVar.f16453c;
                                        eVar.a();
                                    } else {
                                        eVar.a();
                                    }
                                    c10 = 3;
                                } else {
                                    eVar.a();
                                }
                            }
                            c10 = 1;
                        }
                        c10 = 2;
                    } else if (aVar == null) {
                        eVar.a();
                        c10 = 1;
                    } else {
                        eVar.f16451a = 2;
                        eVar.f16453c = aVar;
                        eVar.f16456f = 1;
                        c10 = 2;
                    }
                    eVar.f16455e = iCodePointAt;
                    if (c10 == 1) {
                        iCharCount = Character.charCount(Character.codePointAt(charSequence, i13)) + i13;
                        if (iCharCount >= i11) {
                            break;
                        }
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        break;
                    }
                    if (c10 == 2) {
                        int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                        if (iCharCount2 < i11) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                        }
                        iCharCount = iCharCount2;
                    } else if (c10 == 3) {
                        if (!z10 && b(charSequence, i13, iCharCount, eVar.f16454d.f16468b)) {
                            break;
                        }
                        zA = bVar.a(charSequence, i13, iCharCount, eVar.f16454d.f16468b);
                        i14++;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        if (eVar.f16451a == 2 && eVar.f16453c.f16468b != null && ((eVar.f16456f > 1 || eVar.b()) && i14 < i12 && zA && (z10 || !b(charSequence, i13, iCharCount, eVar.f16453c.f16468b)))) {
            bVar.a(charSequence, i13, iCharCount, eVar.f16453c.f16468b);
        }
        return bVar.getResult();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements b<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f16447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f16448b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f16449c = -1;

        public c(int i10) {
            this.f16447a = i10;
        }

        @Override // R2.h.b
        public final boolean a(CharSequence charSequence, int i10, int i11, n nVar) {
            int i12 = this.f16447a;
            if (i10 > i12 || i12 >= i11) {
                return i11 <= i12;
            }
            this.f16448b = i10;
            this.f16449c = i11;
            return false;
        }

        @Override // R2.h.b
        public final c getResult() {
            return this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d implements b<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f16450a;

        public d(String str) {
            this.f16450a = str;
        }

        @Override // R2.h.b
        public final boolean a(CharSequence charSequence, int i10, int i11, n nVar) {
            if (!TextUtils.equals(charSequence.subSequence(i10, i11), this.f16450a)) {
                return true;
            }
            nVar.f16476c = (nVar.f16476c & 3) | 4;
            return false;
        }

        @Override // R2.h.b
        public final d getResult() {
            return this;
        }
    }
}
