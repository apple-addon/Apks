package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.view.menu.g;
import androidx.core.widget.NestedScrollView;
import com.apple.android.music.R;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class AlertController {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final int f29278A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f29279B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f29280C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final int f29281D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final boolean f29282E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final c f29283F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f29285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.appcompat.app.d f29286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Window f29287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f29288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f29289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RecycleListView f29290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f29291g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Button f29293i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f29294j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Message f29295k;
    public Button l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f29296m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Message f29297n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Button f29298o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f29299p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Message f29300q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public NestedScrollView f29301r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Drawable f29302s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ImageView f29303t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public TextView f29304u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public TextView f29305v;
    public View w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ListAdapter f29306x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f29308z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f29292h = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f29307y = -1;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final a f29284G = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static class RecycleListView extends ListView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f29309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f29310b;

        public RecycleListView(Context context) {
            this(context, null);
        }

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p191j.a.f59963u);
            this.f29310b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, -1);
            this.f29309a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, -1);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Message messageObtain;
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            if (view == alertController.f29293i && (message3 = alertController.f29295k) != null) {
                messageObtain = Message.obtain(message3);
            } else if (view != alertController.l || (message2 = alertController.f29297n) == null) {
                messageObtain = (view != alertController.f29298o || (message = alertController.f29300q) == null) ? null : Message.obtain(message);
            } else {
                messageObtain = Message.obtain(message2);
            }
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            alertController.f29283F.obtainMessage(1, alertController.f29286b).sendToTarget();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContextThemeWrapper f29312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LayoutInflater f29313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Drawable f29314c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CharSequence f29315d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public View f29316e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CharSequence f29317f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public CharSequence f29318g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public DialogInterface.OnClickListener f29319h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public CharSequence f29320i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public DialogInterface.OnClickListener f29321j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public g f29322k;
        public CharSequence[] l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Object f29323m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public DialogInterface.OnClickListener f29324n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public View f29325o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean[] f29326p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f29327q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f29328r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f29329s = -1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public W4.d.a f29330t;

        public b(ContextThemeWrapper contextThemeWrapper) {
            this.f29312a = contextThemeWrapper;
            this.f29313b = (LayoutInflater) contextThemeWrapper.getSystemService("layout_inflater");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<DialogInterface> f29331a;

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == -3 || i10 == -2 || i10 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f29331a.get(), message.what);
            } else {
                if (i10 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends ArrayAdapter<CharSequence> {
        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public final long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public final boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, androidx.appcompat.app.d dVar, Window window) {
        this.f29285a = context;
        this.f29286b = dVar;
        this.f29287c = window;
        c cVar = new c();
        cVar.f29331a = new WeakReference<>(dVar);
        this.f29283F = cVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, p191j.a.f59948e, R.attr.alertDialogStyle, 0);
        this.f29308z = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.f29278A = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.f29279B = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f29280C = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        this.f29281D = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.f29282E = typedArrayObtainStyledAttributes.getBoolean(6, true);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        dVar.c().n(1);
    }

    public static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public static ViewGroup b(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    public final void c(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        Message messageObtainMessage = onClickListener != null ? this.f29283F.obtainMessage(i10, onClickListener) : null;
        if (i10 == -3) {
            this.f29299p = charSequence;
            this.f29300q = messageObtainMessage;
        } else if (i10 == -2) {
            this.f29296m = charSequence;
            this.f29297n = messageObtainMessage;
        } else {
            if (i10 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f29294j = charSequence;
            this.f29295k = messageObtainMessage;
        }
    }
}
