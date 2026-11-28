package p184Id;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.emoji2.text.C8975c;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p205Jd.C2865c;
import p205Jd.InterfaceC2864b;
import p400T2.C6269a;
import p400T2.C6271c;
import p400T2.C6273e;
import p400T2.C6275g;
import p649g1.C18623c;
import p701j.C19253a;

/* JADX INFO: renamed from: Id.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2380l implements InterfaceC2864b {

    /* JADX INFO: renamed from: a */
    public final Object f7693a;

    /* JADX INFO: renamed from: b */
    public final Object f7694b;

    public C2380l(C2865c c2865c, C2378j c2378j) {
        this.f7693a = c2865c;
        this.f7694b = c2378j;
    }

    /* JADX INFO: renamed from: a */
    public KeyListener m3746a(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((C6269a) this.f7694b).f21052a.getClass();
        if (keyListener instanceof C6273e) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new C6273e(keyListener);
    }

    /* JADX INFO: renamed from: b */
    public void m3747b(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = ((EditText) this.f7693a).getContext().obtainStyledAttributes(attributeSet, C19253a.f61520i, i10, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            m3749d(z10);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public C6271c m3748c(InputConnection inputConnection, EditorInfo editorInfo) {
        C6269a c6269a = (C6269a) this.f7694b;
        if (inputConnection == null) {
            c6269a.getClass();
            inputConnection = null;
        } else {
            C6269a.a aVar = c6269a.f21052a;
            aVar.getClass();
            if (!(inputConnection instanceof C6271c)) {
                inputConnection = new C6271c(aVar.f21053a, inputConnection, editorInfo);
            }
        }
        return (C6271c) inputConnection;
    }

    /* JADX INFO: renamed from: d */
    public void m3749d(boolean z10) {
        C6275g c6275g = ((C6269a) this.f7694b).f21052a.f21054b;
        if (c6275g.f21073c != z10) {
            if (c6275g.f21072b != null) {
                C8975c c8975cM12121a = C8975c.m12121a();
                C6275g.a aVar = c6275g.f21072b;
                c8975cM12121a.getClass();
                C18623c.m24751f(aVar, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = c8975cM12121a.f31277a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    c8975cM12121a.f31278b.remove(aVar);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th2) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th2;
                }
            }
            c6275g.f21073c = z10;
            if (z10) {
                C6275g.m8614a(c6275g.f21071a, C8975c.m12121a().m12124c());
            }
        }
    }

    @Override // p535Zh.InterfaceC8343a
    public Object get() {
        return new C2379k((Context) ((C2865c) this.f7693a).f9433a, (C2377i) ((C2378j) this.f7694b).get());
    }

    public C2380l(EditText editText) {
        this.f7693a = editText;
        this.f7694b = new C6269a(editText);
    }
}
