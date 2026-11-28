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
import androidx.appcompat.view.menu.DialogInterfaceOnKeyListenerC8607g;
import androidx.core.widget.NestedScrollView;
import com.apple.android.music.R;
import java.lang.ref.WeakReference;
import p462W4.C7411d;
import p701j.C19253a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class AlertController {

    /* JADX INFO: renamed from: A */
    public final int f29695A;

    /* JADX INFO: renamed from: B */
    public final int f29696B;

    /* JADX INFO: renamed from: C */
    public final int f29697C;

    /* JADX INFO: renamed from: D */
    public final int f29698D;

    /* JADX INFO: renamed from: E */
    public final boolean f29699E;

    /* JADX INFO: renamed from: F */
    public final HandlerC8593c f29700F;

    /* JADX INFO: renamed from: a */
    public final Context f29702a;

    /* JADX INFO: renamed from: b */
    public final DialogInterfaceC8598d f29703b;

    /* JADX INFO: renamed from: c */
    public final Window f29704c;

    /* JADX INFO: renamed from: d */
    public CharSequence f29705d;

    /* JADX INFO: renamed from: e */
    public CharSequence f29706e;

    /* JADX INFO: renamed from: f */
    public RecycleListView f29707f;

    /* JADX INFO: renamed from: g */
    public View f29708g;

    /* JADX INFO: renamed from: i */
    public Button f29710i;

    /* JADX INFO: renamed from: j */
    public CharSequence f29711j;

    /* JADX INFO: renamed from: k */
    public Message f29712k;

    /* JADX INFO: renamed from: l */
    public Button f29713l;

    /* JADX INFO: renamed from: m */
    public CharSequence f29714m;

    /* JADX INFO: renamed from: n */
    public Message f29715n;

    /* JADX INFO: renamed from: o */
    public Button f29716o;

    /* JADX INFO: renamed from: p */
    public CharSequence f29717p;

    /* JADX INFO: renamed from: q */
    public Message f29718q;

    /* JADX INFO: renamed from: r */
    public NestedScrollView f29719r;

    /* JADX INFO: renamed from: s */
    public Drawable f29720s;

    /* JADX INFO: renamed from: t */
    public ImageView f29721t;

    /* JADX INFO: renamed from: u */
    public TextView f29722u;

    /* JADX INFO: renamed from: v */
    public TextView f29723v;

    /* JADX INFO: renamed from: w */
    public View f29724w;

    /* JADX INFO: renamed from: x */
    public ListAdapter f29725x;

    /* JADX INFO: renamed from: z */
    public final int f29727z;

    /* JADX INFO: renamed from: h */
    public boolean f29709h = false;

    /* JADX INFO: renamed from: y */
    public int f29726y = -1;

    /* JADX INFO: renamed from: G */
    public final ViewOnClickListenerC8591a f29701G = new ViewOnClickListenerC8591a();

    /* JADX INFO: compiled from: MusicApp */
    public static class RecycleListView extends ListView {

        /* JADX INFO: renamed from: a */
        public final int f29728a;

        /* JADX INFO: renamed from: b */
        public final int f29729b;

        public RecycleListView(Context context) {
            this(context, null);
        }

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C19253a.f61532u);
            this.f29729b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, -1);
            this.f29728a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, -1);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$a */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnClickListenerC8591a implements View.OnClickListener {
        public ViewOnClickListenerC8591a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Message messageObtain;
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            if (view == alertController.f29710i && (message3 = alertController.f29712k) != null) {
                messageObtain = Message.obtain(message3);
            } else if (view != alertController.f29713l || (message2 = alertController.f29715n) == null) {
                messageObtain = (view != alertController.f29716o || (message = alertController.f29718q) == null) ? null : Message.obtain(message);
            } else {
                messageObtain = Message.obtain(message2);
            }
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            alertController.f29700F.obtainMessage(1, alertController.f29703b).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8592b {

        /* JADX INFO: renamed from: a */
        public final ContextThemeWrapper f29731a;

        /* JADX INFO: renamed from: b */
        public final LayoutInflater f29732b;

        /* JADX INFO: renamed from: c */
        public Drawable f29733c;

        /* JADX INFO: renamed from: d */
        public CharSequence f29734d;

        /* JADX INFO: renamed from: e */
        public View f29735e;

        /* JADX INFO: renamed from: f */
        public CharSequence f29736f;

        /* JADX INFO: renamed from: g */
        public CharSequence f29737g;

        /* JADX INFO: renamed from: h */
        public DialogInterface.OnClickListener f29738h;

        /* JADX INFO: renamed from: i */
        public CharSequence f29739i;

        /* JADX INFO: renamed from: j */
        public DialogInterface.OnClickListener f29740j;

        /* JADX INFO: renamed from: k */
        public DialogInterfaceOnKeyListenerC8607g f29741k;

        /* JADX INFO: renamed from: l */
        public CharSequence[] f29742l;

        /* JADX INFO: renamed from: m */
        public Object f29743m;

        /* JADX INFO: renamed from: n */
        public DialogInterface.OnClickListener f29744n;

        /* JADX INFO: renamed from: o */
        public View f29745o;

        /* JADX INFO: renamed from: p */
        public boolean[] f29746p;

        /* JADX INFO: renamed from: q */
        public boolean f29747q;

        /* JADX INFO: renamed from: r */
        public boolean f29748r;

        /* JADX INFO: renamed from: s */
        public int f29749s = -1;

        /* JADX INFO: renamed from: t */
        public C7411d.a f29750t;

        public C8592b(ContextThemeWrapper contextThemeWrapper) {
            this.f29731a = contextThemeWrapper;
            this.f29732b = (LayoutInflater) contextThemeWrapper.getSystemService("layout_inflater");
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class HandlerC8593c extends Handler {

        /* JADX INFO: renamed from: a */
        public WeakReference<DialogInterface> f29751a;

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == -3 || i10 == -2 || i10 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f29751a.get(), message.what);
            } else {
                if (i10 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8594d extends ArrayAdapter<CharSequence> {
        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public final long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public final boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, DialogInterfaceC8598d dialogInterfaceC8598d, Window window) {
        this.f29702a = context;
        this.f29703b = dialogInterfaceC8598d;
        this.f29704c = window;
        HandlerC8593c handlerC8593c = new HandlerC8593c();
        handlerC8593c.f29751a = new WeakReference<>(dialogInterfaceC8598d);
        this.f29700F = handlerC8593c;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, C19253a.f61516e, R.attr.alertDialogStyle, 0);
        this.f29727z = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.f29695A = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.f29696B = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f29697C = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        this.f29698D = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.f29699E = typedArrayObtainStyledAttributes.getBoolean(6, true);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        dialogInterfaceC8598d.m26168c().mo26115n(1);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m11188a(View view) {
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
            if (m11188a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static ViewGroup m11189b(View view, View view2) {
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

    /* JADX INFO: renamed from: c */
    public final void m11190c(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        Message messageObtainMessage = onClickListener != null ? this.f29700F.obtainMessage(i10, onClickListener) : null;
        if (i10 == -3) {
            this.f29717p = charSequence;
            this.f29718q = messageObtainMessage;
        } else if (i10 == -2) {
            this.f29714m = charSequence;
            this.f29715n = messageObtainMessage;
        } else {
            if (i10 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f29711j = charSequence;
            this.f29712k = messageObtainMessage;
        }
    }
}
