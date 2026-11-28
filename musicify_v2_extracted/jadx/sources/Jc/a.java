package Jc;

import N5.b0;
import Re.Q;
import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.lifecycle.C;
import com.apple.android.music.R;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.measurement.Y4;
import com.google.android.gms.internal.measurement.Z4;
import java.io.File;
import kotlin.jvm.internal.l;
import p330q.e0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class a implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9304a;

    public /* synthetic */ a(int i10) {
        this.f9304a = i10;
    }

    public static final C b(View view) {
        l.g(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_lifecycle_owner);
            C c10 = tag instanceof C ? (C) tag : null;
            if (c10 != null) {
                return c10;
            }
            Object objF = b0.f(view);
            view = objF instanceof View ? (View) objF : null;
        }
        return null;
    }

    public static void c(InputConnection inputConnection, EditorInfo editorInfo, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
            if (parent instanceof e0) {
                editorInfo.hintText = ((e0) parent).a();
                return;
            }
        }
    }

    public static final File d(Context context, String name) {
        l.g(context, "<this>");
        l.g(name, "name");
        return J2.a.d(context, name.concat(".preferences_pb"));
    }

    public static final void e(View view, C c10) {
        l.g(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, c10);
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f9304a) {
            case 2:
                return Long.valueOf(((L4) I4.f53457b.get()).m0());
            default:
                return Boolean.valueOf(((Y4) Z4.f53671b.get()).b());
        }
    }
}
