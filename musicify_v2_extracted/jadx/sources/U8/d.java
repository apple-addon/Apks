package U8;

import android.view.MotionEvent;
import android.view.View;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewDataBinding f22223a;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        boolean h(View view, MotionEvent motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(a aVar) {
        this.f22223a = (ViewDataBinding) aVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [U8.d$a, androidx.databinding.ViewDataBinding] */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f22223a.h(view, motionEvent);
    }
}
