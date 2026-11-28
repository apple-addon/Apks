package T2;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f20803a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f20804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f20805b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f20806c = true;

        public a(TextView textView) {
            this.f20804a = textView;
            this.f20805b = new d(textView);
        }

        @Override // T2.f.b
        public final InputFilter[] a(InputFilter[] inputFilterArr) {
            if (!this.f20806c) {
                SparseArray sparseArray = new SparseArray(1);
                for (int i10 = 0; i10 < inputFilterArr.length; i10++) {
                    InputFilter inputFilter = inputFilterArr[i10];
                    if (inputFilter instanceof d) {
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
                d dVar = this.f20805b;
                if (i13 >= length2) {
                    InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                    System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                    inputFilterArr3[length2] = dVar;
                    return inputFilterArr3;
                }
                if (inputFilterArr[i13] == dVar) {
                    return inputFilterArr;
                }
                i13++;
            }
        }

        @Override // T2.f.b
        public final boolean b() {
            return this.f20806c;
        }

        @Override // T2.f.b
        public final void c(boolean z10) {
            if (z10) {
                TextView textView = this.f20804a;
                textView.setTransformationMethod(e(textView.getTransformationMethod()));
            }
        }

        @Override // T2.f.b
        public final void d(boolean z10) {
            this.f20806c = z10;
            TextView textView = this.f20804a;
            textView.setTransformationMethod(e(textView.getTransformationMethod()));
            textView.setFilters(a(textView.getFilters()));
        }

        @Override // T2.f.b
        public final TransformationMethod e(TransformationMethod transformationMethod) {
            if (this.f20806c) {
                return ((transformationMethod instanceof h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new h(transformationMethod);
            }
            return transformationMethod instanceof h ? ((h) transformationMethod).f20812a : transformationMethod;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public InputFilter[] a(InputFilter[] inputFilterArr) {
            throw null;
        }

        public boolean b() {
            throw null;
        }

        public void c(boolean z10) {
            throw null;
        }

        public void d(boolean z10) {
            throw null;
        }

        public TransformationMethod e(TransformationMethod transformationMethod) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f20807a;

        public c(TextView textView) {
            this.f20807a = new a(textView);
        }

        @Override // T2.f.b
        public final InputFilter[] a(InputFilter[] inputFilterArr) {
            return !androidx.emoji2.text.c.d() ? inputFilterArr : this.f20807a.a(inputFilterArr);
        }

        @Override // T2.f.b
        public final boolean b() {
            return this.f20807a.f20806c;
        }

        @Override // T2.f.b
        public final void c(boolean z10) {
            if (androidx.emoji2.text.c.d()) {
                this.f20807a.c(z10);
            }
        }

        @Override // T2.f.b
        public final void d(boolean z10) {
            boolean zD = androidx.emoji2.text.c.d();
            a aVar = this.f20807a;
            if (zD) {
                aVar.d(z10);
            } else {
                aVar.f20806c = z10;
            }
        }

        @Override // T2.f.b
        public final TransformationMethod e(TransformationMethod transformationMethod) {
            return !androidx.emoji2.text.c.d() ? transformationMethod : this.f20807a.e(transformationMethod);
        }
    }

    public f(TextView textView) {
        this.f20803a = new c(textView);
    }
}
