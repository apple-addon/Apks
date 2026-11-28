package p400T2;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.emoji2.text.C8975c;

/* JADX INFO: renamed from: T2.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6274f {

    /* JADX INFO: renamed from: a */
    public final b f21066a;

    /* JADX INFO: renamed from: T2.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends b {

        /* JADX INFO: renamed from: a */
        public final TextView f21067a;

        /* JADX INFO: renamed from: b */
        public final C6272d f21068b;

        /* JADX INFO: renamed from: c */
        public boolean f21069c = true;

        public a(TextView textView) {
            this.f21067a = textView;
            this.f21068b = new C6272d(textView);
        }

        @Override // p400T2.C6274f.b
        /* JADX INFO: renamed from: a */
        public final InputFilter[] mo8609a(InputFilter[] inputFilterArr) {
            if (!this.f21069c) {
                SparseArray sparseArray = new SparseArray(1);
                for (int i10 = 0; i10 < inputFilterArr.length; i10++) {
                    InputFilter inputFilter = inputFilterArr[i10];
                    if (inputFilter instanceof C6272d) {
                        sparseArray.put(i10, inputFilter);
                    }
                }
                if (sparseArray.size() == 0) {
                    return inputFilterArr;
                }
                int length = inputFilterArr.length;
                InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
                int i11 = 0;
                for (int i12 = 0; i12 < length; i12++) {
                    if (sparseArray.indexOfKey(i12) < 0) {
                        inputFilterArr2[i11] = inputFilterArr[i12];
                        i11++;
                    }
                }
                return inputFilterArr2;
            }
            int length2 = inputFilterArr.length;
            int i13 = 0;
            while (true) {
                C6272d c6272d = this.f21068b;
                if (i13 >= length2) {
                    InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                    System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                    inputFilterArr3[length2] = c6272d;
                    return inputFilterArr3;
                }
                if (inputFilterArr[i13] == c6272d) {
                    return inputFilterArr;
                }
                i13++;
            }
        }

        @Override // p400T2.C6274f.b
        /* JADX INFO: renamed from: b */
        public final boolean mo8610b() {
            return this.f21069c;
        }

        @Override // p400T2.C6274f.b
        /* JADX INFO: renamed from: c */
        public final void mo8611c(boolean z10) {
            if (z10) {
                TextView textView = this.f21067a;
                textView.setTransformationMethod(mo8613e(textView.getTransformationMethod()));
            }
        }

        @Override // p400T2.C6274f.b
        /* JADX INFO: renamed from: d */
        public final void mo8612d(boolean z10) {
            this.f21069c = z10;
            TextView textView = this.f21067a;
            textView.setTransformationMethod(mo8613e(textView.getTransformationMethod()));
            textView.setFilters(mo8609a(textView.getFilters()));
        }

        @Override // p400T2.C6274f.b
        /* JADX INFO: renamed from: e */
        public final TransformationMethod mo8613e(TransformationMethod transformationMethod) {
            if (this.f21069c) {
                return ((transformationMethod instanceof C6276h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new C6276h(transformationMethod);
            }
            return transformationMethod instanceof C6276h ? ((C6276h) transformationMethod).f21075a : transformationMethod;
        }
    }

    /* JADX INFO: renamed from: T2.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        /* JADX INFO: renamed from: a */
        public InputFilter[] mo8609a(InputFilter[] inputFilterArr) {
            throw null;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo8610b() {
            throw null;
        }

        /* JADX INFO: renamed from: c */
        public void mo8611c(boolean z10) {
            throw null;
        }

        /* JADX INFO: renamed from: d */
        public void mo8612d(boolean z10) {
            throw null;
        }

        /* JADX INFO: renamed from: e */
        public TransformationMethod mo8613e(TransformationMethod transformationMethod) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: T2.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends b {

        /* JADX INFO: renamed from: a */
        public final a f21070a;

        public c(TextView textView) {
            this.f21070a = new a(textView);
        }

        @Override // p400T2.C6274f.b
        /* JADX INFO: renamed from: a */
        public final InputFilter[] mo8609a(InputFilter[] inputFilterArr) {
            return !C8975c.m12122d() ? inputFilterArr : this.f21070a.mo8609a(inputFilterArr);
        }

        @Override // p400T2.C6274f.b
        /* JADX INFO: renamed from: b */
        public final boolean mo8610b() {
            return this.f21070a.f21069c;
        }

        @Override // p400T2.C6274f.b
        /* JADX INFO: renamed from: c */
        public final void mo8611c(boolean z10) {
            if (C8975c.m12122d()) {
                this.f21070a.mo8611c(z10);
            }
        }

        @Override // p400T2.C6274f.b
        /* JADX INFO: renamed from: d */
        public final void mo8612d(boolean z10) {
            boolean zM12122d = C8975c.m12122d();
            a aVar = this.f21070a;
            if (zM12122d) {
                aVar.mo8612d(z10);
            } else {
                aVar.f21069c = z10;
            }
        }

        @Override // p400T2.C6274f.b
        /* JADX INFO: renamed from: e */
        public final TransformationMethod mo8613e(TransformationMethod transformationMethod) {
            return !C8975c.m12122d() ? transformationMethod : this.f21070a.mo8613e(transformationMethod);
        }
    }

    public C6274f(TextView textView) {
        this.f21066a = new c(textView);
    }
}
