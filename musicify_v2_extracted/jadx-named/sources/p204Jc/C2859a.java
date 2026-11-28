package p204Jc;

import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17109Z4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17102Y4;
import java.io.File;
import kotlin.jvm.internal.C19981l;
import p194J2.C2443a;
import p279N5.C3874b0;
import p371Re.InterfaceC5193Q;
import p821q.InterfaceC21707e0;

/* JADX INFO: renamed from: Jc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C2859a implements InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9416a;

    public /* synthetic */ C2859a(int i10) {
        this.f9416a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC9131C m4704b(View view) {
        C19981l.m26525g(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_lifecycle_owner);
            InterfaceC9131C interfaceC9131C = tag instanceof InterfaceC9131C ? (InterfaceC9131C) tag : null;
            if (interfaceC9131C != null) {
                return interfaceC9131C;
            }
            Object objM5961f = C3874b0.m5961f(view);
            view = objM5961f instanceof View ? (View) objM5961f : null;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static void m4705c(InputConnection inputConnection, EditorInfo editorInfo, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
            if (parent instanceof InterfaceC21707e0) {
                editorInfo.hintText = ((InterfaceC21707e0) parent).m28402a();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static final File m4706d(Context context, String name) {
        C19981l.m26525g(context, "<this>");
        C19981l.m26525g(name, "name");
        return C2443a.m3841d(context, name.concat(".preferences_pb"));
    }

    /* JADX INFO: renamed from: e */
    public static final void m4707e(View view, InterfaceC9131C interfaceC9131C) {
        C19981l.m26525g(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, interfaceC9131C);
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f9416a) {
            case 2:
                return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20938m0());
            default:
                return Boolean.valueOf(((InterfaceC17102Y4) C17109Z4.f55115b.get()).mo21387b());
        }
    }
}
