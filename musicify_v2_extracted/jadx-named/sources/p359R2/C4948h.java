package p359R2;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.KeyEvent;
import androidx.emoji2.text.C8975c;
import java.util.Iterator;
import java.util.Set;
import p380S2.C5724a;
import p771n2.C20729c;

/* JADX INFO: renamed from: R2.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4948h {

    /* JADX INFO: renamed from: a */
    public final C8975c.d f16643a;

    /* JADX INFO: renamed from: b */
    public final C4952l f16644b;

    /* JADX INFO: renamed from: c */
    public final C4943c f16645c;

    /* JADX INFO: renamed from: R2.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements b<C4956p> {

        /* JADX INFO: renamed from: a */
        public C4956p f16646a;

        /* JADX INFO: renamed from: b */
        public final C8975c.d f16647b;

        public a(C4956p c4956p, C8975c.d dVar) {
            this.f16646a = c4956p;
            this.f16647b = dVar;
        }

        @Override // p359R2.C4948h.b
        /* JADX INFO: renamed from: a */
        public final boolean mo7185a(CharSequence charSequence, int i10, int i11, C4954n c4954n) {
            if ((c4954n.f16677c & 4) > 0) {
                return true;
            }
            if (this.f16646a == null) {
                this.f16646a = new C4956p(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            this.f16647b.getClass();
            this.f16646a.setSpan(new C4955o(c4954n), i10, i11, 33);
            return true;
        }

        @Override // p359R2.C4948h.b
        public final C4956p getResult() {
            return this.f16646a;
        }
    }

    /* JADX INFO: renamed from: R2.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
        /* JADX INFO: renamed from: a */
        boolean mo7185a(CharSequence charSequence, int i10, int i11, C4954n c4954n);

        T getResult();
    }

    /* JADX INFO: renamed from: R2.h$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public int f16652a = 1;

        /* JADX INFO: renamed from: b */
        public final C4952l.a f16653b;

        /* JADX INFO: renamed from: c */
        public C4952l.a f16654c;

        /* JADX INFO: renamed from: d */
        public C4952l.a f16655d;

        /* JADX INFO: renamed from: e */
        public int f16656e;

        /* JADX INFO: renamed from: f */
        public int f16657f;

        public e(C4952l.a aVar) {
            this.f16653b = aVar;
            this.f16654c = aVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m7186a() {
            this.f16652a = 1;
            this.f16654c = this.f16653b;
            this.f16657f = 0;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m7187b() {
            C5724a c5724aM7196b = this.f16654c.f16669b.m7196b();
            int iM8292a = c5724aM7196b.m8292a(6);
            return !(iM8292a == 0 || c5724aM7196b.f19344b.get(iM8292a + c5724aM7196b.f19343a) == 0) || this.f16656e == 65039;
        }
    }

    public C4948h(C4952l c4952l, C8975c.d dVar, C4943c c4943c, Set set) {
        this.f16643a = dVar;
        this.f16644b = c4952l;
        this.f16645c = c4943c;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            m7184c(str, 0, str.length(), 1, true, new d(str));
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m7182a(Editable editable, KeyEvent keyEvent, boolean z10) {
        AbstractC4949i[] abstractC4949iArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (abstractC4949iArr = (AbstractC4949i[]) editable.getSpans(selectionStart, selectionEnd, AbstractC4949i.class)) != null && abstractC4949iArr.length > 0) {
                for (AbstractC4949i abstractC4949i : abstractC4949iArr) {
                    int spanStart = editable.getSpanStart(abstractC4949i);
                    int spanEnd = editable.getSpanEnd(abstractC4949i);
                    if ((z10 && spanStart == selectionStart) || ((!z10 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m7183b(CharSequence charSequence, int i10, int i11, C4954n c4954n) {
        if ((c4954n.f16677c & 3) == 0) {
            C4943c c4943c = this.f16645c;
            C5724a c5724aM7196b = c4954n.m7196b();
            int iM8292a = c5724aM7196b.m8292a(8);
            if (iM8292a != 0) {
                c5724aM7196b.f19344b.getShort(iM8292a + c5724aM7196b.f19343a);
            }
            c4943c.getClass();
            ThreadLocal<StringBuilder> threadLocal = C4943c.f16636b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb2 = threadLocal.get();
            sb2.setLength(0);
            while (i10 < i11) {
                sb2.append(charSequence.charAt(i10));
                i10++;
            }
            TextPaint textPaint = c4943c.f16637a;
            String string = sb2.toString();
            int i12 = C20729c.f67330a;
            boolean zHasGlyph = textPaint.hasGlyph(string);
            int i13 = c4954n.f16677c & 4;
            c4954n.f16677c = zHasGlyph ? i13 | 2 : i13 | 1;
        }
        return (c4954n.f16677c & 3) == 2;
    }

    /* JADX INFO: renamed from: c */
    public final <T> T m7184c(CharSequence charSequence, int i10, int i11, int i12, boolean z10, b<T> bVar) {
        int i13;
        char c10;
        e eVar = new e(this.f16644b.f16666c);
        int iCodePointAt = Character.codePointAt(charSequence, i10);
        boolean zMo7185a = true;
        int i14 = 0;
        int iCharCount = i10;
        loop0: while (true) {
            i13 = iCharCount;
            while (true) {
                if (iCharCount < i11 && i14 < i12 && zMo7185a) {
                    SparseArray<C4952l.a> sparseArray = eVar.f16654c.f16668a;
                    C4952l.a aVar = sparseArray == null ? null : sparseArray.get(iCodePointAt);
                    if (eVar.f16652a == 2) {
                        if (aVar != null) {
                            eVar.f16654c = aVar;
                            eVar.f16657f++;
                        } else {
                            if (iCodePointAt == 65038) {
                                eVar.m7186a();
                            } else if (iCodePointAt != 65039) {
                                C4952l.a aVar2 = eVar.f16654c;
                                if (aVar2.f16669b != null) {
                                    if (eVar.f16657f != 1) {
                                        eVar.f16655d = aVar2;
                                        eVar.m7186a();
                                    } else if (eVar.m7187b()) {
                                        eVar.f16655d = eVar.f16654c;
                                        eVar.m7186a();
                                    } else {
                                        eVar.m7186a();
                                    }
                                    c10 = 3;
                                } else {
                                    eVar.m7186a();
                                }
                            }
                            c10 = 1;
                        }
                        c10 = 2;
                    } else if (aVar == null) {
                        eVar.m7186a();
                        c10 = 1;
                    } else {
                        eVar.f16652a = 2;
                        eVar.f16654c = aVar;
                        eVar.f16657f = 1;
                        c10 = 2;
                    }
                    eVar.f16656e = iCodePointAt;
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
                        if (!z10 && m7183b(charSequence, i13, iCharCount, eVar.f16655d.f16669b)) {
                            break;
                        }
                        zMo7185a = bVar.mo7185a(charSequence, i13, iCharCount, eVar.f16655d.f16669b);
                        i14++;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        if (eVar.f16652a == 2 && eVar.f16654c.f16669b != null && ((eVar.f16657f > 1 || eVar.m7187b()) && i14 < i12 && zMo7185a && (z10 || !m7183b(charSequence, i13, iCharCount, eVar.f16654c.f16669b)))) {
            bVar.mo7185a(charSequence, i13, iCharCount, eVar.f16654c.f16669b);
        }
        return bVar.getResult();
    }

    /* JADX INFO: renamed from: R2.h$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c implements b<c> {

        /* JADX INFO: renamed from: a */
        public final int f16648a;

        /* JADX INFO: renamed from: b */
        public int f16649b = -1;

        /* JADX INFO: renamed from: c */
        public int f16650c = -1;

        public c(int i10) {
            this.f16648a = i10;
        }

        @Override // p359R2.C4948h.b
        /* JADX INFO: renamed from: a */
        public final boolean mo7185a(CharSequence charSequence, int i10, int i11, C4954n c4954n) {
            int i12 = this.f16648a;
            if (i10 > i12 || i12 >= i11) {
                return i11 <= i12;
            }
            this.f16649b = i10;
            this.f16650c = i11;
            return false;
        }

        @Override // p359R2.C4948h.b
        public final c getResult() {
            return this;
        }
    }

    /* JADX INFO: renamed from: R2.h$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements b<d> {

        /* JADX INFO: renamed from: a */
        public final String f16651a;

        public d(String str) {
            this.f16651a = str;
        }

        @Override // p359R2.C4948h.b
        /* JADX INFO: renamed from: a */
        public final boolean mo7185a(CharSequence charSequence, int i10, int i11, C4954n c4954n) {
            if (!TextUtils.equals(charSequence.subSequence(i10, i11), this.f16651a)) {
                return true;
            }
            c4954n.f16677c = (c4954n.f16677c & 3) | 4;
            return false;
        }

        @Override // p359R2.C4948h.b
        public final d getResult() {
            return this;
        }
    }
}
