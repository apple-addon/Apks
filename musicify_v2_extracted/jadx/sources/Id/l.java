package Id;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l implements Jd.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7613b;

    public l(Jd.c cVar, j jVar) {
        this.f7612a = cVar;
        this.f7613b = jVar;
    }

    public KeyListener a(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((T2.a) this.f7613b).f20789a.getClass();
        if (keyListener instanceof T2.e) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new T2.e(keyListener);
    }

    public void b(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = ((EditText) this.f7612a).getContext().obtainStyledAttributes(attributeSet, p191j.a.f59952i, i10, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            d(z10);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public T2.c c(InputConnection inputConnection, EditorInfo editorInfo) {
        T2.a aVar = (T2.a) this.f7613b;
        if (inputConnection == null) {
            aVar.getClass();
            inputConnection = null;
        } else {
            T2.a.C0209a c0209a = aVar.f20789a;
            c0209a.getClass();
            if (!(inputConnection instanceof T2.c)) {
                inputConnection = new T2.c(c0209a.f20790a, inputConnection, editorInfo);
            }
        }
        return (T2.c) inputConnection;
    }

    public void d(boolean z10) {
        T2.g gVar = ((T2.a) this.f7613b).f20789a.f20791b;
        if (gVar.f20810c != z10) {
            if (gVar.f20809b != null) {
                androidx.emoji2.text.c cVarA = androidx.emoji2.text.c.a();
                T2.g.a aVar = gVar.f20809b;
                cVarA.getClass();
                p133g1.c.f(aVar, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = cVarA.f30820a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    cVarA.f30821b.remove(aVar);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th2) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th2;
                }
            }
            gVar.f20810c = z10;
            if (z10) {
                T2.g.a(gVar.f20808a, androidx.emoji2.text.c.a().c());
            }
        }
    }

    @Override // Zh.a
    public Object get() {
        return new k((Context) ((Jd.c) this.f7612a).f9321a, (i) ((j) this.f7613b).get());
    }

    public l(EditText editText) {
        this.f7612a = editText;
        this.f7613b = new T2.a(editText);
    }
}
