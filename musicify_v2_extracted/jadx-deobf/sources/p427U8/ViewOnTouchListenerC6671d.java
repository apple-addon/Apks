package p427U8;

import android.view.MotionEvent;
import android.view.View;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: renamed from: U8.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnTouchListenerC6671d implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final ViewDataBinding f22509a;

    /* JADX INFO: renamed from: U8.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: h */
        boolean mo9032h(View view, MotionEvent motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewOnTouchListenerC6671d(a aVar) {
        this.f22509a = (ViewDataBinding) aVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [U8.d$a, androidx.databinding.ViewDataBinding] */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f22509a.mo9032h(view, motionEvent);
    }
}
