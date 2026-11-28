package p943x2;

import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import com.apple.android.music.R;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import p965y2.C25281j;
import p965y2.C25282k;
import p965y2.InterfaceC25283l;

/* JADX INFO: renamed from: x2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C24879a {

    /* JADX INFO: renamed from: c */
    public static final View.AccessibilityDelegate f84687c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a */
    public final View.AccessibilityDelegate f84688a;

    /* JADX INFO: renamed from: b */
    public final a f84689b;

    /* JADX INFO: renamed from: x2.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends View.AccessibilityDelegate {

        /* JADX INFO: renamed from: a */
        public final C24879a f84690a;

        public a(C24879a c24879a) {
            this.f84690a = c24879a;
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f84690a.mo12110a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            C25282k c25282kMo3129b = this.f84690a.mo3129b(view);
            if (c25282kMo3129b != null) {
                return c25282kMo3129b.f86707a;
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f84690a.mo11664c(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            C25281j c25281j = new C25281j(accessibilityNodeInfo);
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            accessibilityNodeInfo.setScreenReaderFocusable(Boolean.valueOf(C24861E.h.m30955c(view)).booleanValue());
            accessibilityNodeInfo.setHeading(Boolean.valueOf(C24861E.h.m30954b(view)).booleanValue());
            accessibilityNodeInfo.setPaneTitle(C24861E.h.m30953a(view));
            accessibilityNodeInfo.setStateDescription(C24861E.j.m30961b(view));
            this.f84690a.mo1513d(view, c25281j);
            accessibilityNodeInfo.getText();
            List list = (List) view.getTag(R.id.tag_accessibility_actions);
            if (list == null) {
                list = Collections.EMPTY_LIST;
            }
            for (int i10 = 0; i10 < list.size(); i10++) {
                c25281j.m31337b((C25281j.a) list.get(i10));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f84690a.mo13303e(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f84690a.mo12111f(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            return this.f84690a.mo1514g(view, i10, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void sendAccessibilityEvent(View view, int i10) {
            this.f84690a.mo13304h(view, i10);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f84690a.mo13305i(view, accessibilityEvent);
        }
    }

    public C24879a() {
        this(f84687c);
    }

    /* JADX INFO: renamed from: a */
    public boolean mo12110a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f84688a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: b */
    public C25282k mo3129b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f84688a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new C25282k(accessibilityNodeProvider);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public void mo11664c(View view, AccessibilityEvent accessibilityEvent) {
        this.f84688a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: d */
    public void mo1513d(View view, C25281j c25281j) {
        this.f84688a.onInitializeAccessibilityNodeInfo(view, c25281j.f86683a);
    }

    /* JADX INFO: renamed from: e */
    public void mo13303e(View view, AccessibilityEvent accessibilityEvent) {
        this.f84688a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: f */
    public boolean mo12111f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f84688a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: g */
    public boolean mo1514g(View view, int i10, Bundle bundle) {
        boolean zPerformAccessibilityAction;
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        List list = (List) view.getTag(R.id.tag_accessibility_actions);
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        boolean z10 = false;
        int i11 = 0;
        while (true) {
            if (i11 < list.size()) {
                C25281j.a aVar = (C25281j.a) list.get(i11);
                if (aVar.m31347a() == i10) {
                    InterfaceC25283l interfaceC25283l = aVar.f86703d;
                    if (interfaceC25283l != null) {
                        Class<? extends InterfaceC25283l.a> cls = aVar.f86702c;
                        if (cls != null) {
                            try {
                                cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]).getClass();
                            } catch (Exception unused) {
                            }
                        }
                        zPerformAccessibilityAction = interfaceC25283l.mo1208a(view);
                        break;
                    }
                } else {
                    i11++;
                }
            }
            zPerformAccessibilityAction = false;
            break;
        }
        if (!zPerformAccessibilityAction) {
            zPerformAccessibilityAction = this.f84688a.performAccessibilityAction(view, i10, bundle);
        }
        if (zPerformAccessibilityAction || i10 != R.id.accessibility_action_clickable_span || bundle == null) {
            return zPerformAccessibilityAction;
        }
        int i12 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i12)) != null && (clickableSpan = (ClickableSpan) weakReference.get()) != null) {
            CharSequence text = view.createAccessibilityNodeInfo().getText();
            ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
            for (int i13 = 0; clickableSpanArr != null && i13 < clickableSpanArr.length; i13++) {
                if (clickableSpan.equals(clickableSpanArr[i13])) {
                    clickableSpan.onClick(view);
                    z10 = true;
                    break;
                }
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: h */
    public void mo13304h(View view, int i10) {
        this.f84688a.sendAccessibilityEvent(view, i10);
    }

    /* JADX INFO: renamed from: i */
    public void mo13305i(View view, AccessibilityEvent accessibilityEvent) {
        this.f84688a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public C24879a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f84688a = accessibilityDelegate;
        this.f84689b = new a(this);
    }
}
