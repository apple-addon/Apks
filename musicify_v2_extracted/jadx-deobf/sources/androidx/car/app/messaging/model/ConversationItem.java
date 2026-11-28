package androidx.car.app.messaging.model;

import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import androidx.car.app.model.InterfaceC8750i;
import com.apple.android.music.library3.librarypin.C13018p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p040Bi.C0414e;
import p649g1.C18623c;
import p725k2.C19660t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ConversationItem implements InterfaceC8750i {
    private final List<Action> mActions;
    private final InterfaceC8707b mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final C19660t mSelf;
    private final CarText mTitle;

    /* JADX INFO: renamed from: androidx.car.app.messaging.model.ConversationItem$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C8704a implements InterfaceC8706a {
    }

    /* JADX INFO: renamed from: androidx.car.app.messaging.model.ConversationItem$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8705b {

        /* JADX INFO: renamed from: a */
        public final String f30318a;

        /* JADX INFO: renamed from: b */
        public final CarText f30319b;

        /* JADX INFO: renamed from: c */
        public final C19660t f30320c;

        /* JADX INFO: renamed from: d */
        public final CarIcon f30321d;

        /* JADX INFO: renamed from: e */
        public final boolean f30322e;

        /* JADX INFO: renamed from: f */
        public List<CarMessage> f30323f;

        /* JADX INFO: renamed from: g */
        public final InterfaceC8707b f30324g;

        /* JADX INFO: renamed from: h */
        public final ArrayList f30325h;

        public C8705b(ConversationItem conversationItem) {
            this.f30318a = conversationItem.getId();
            this.f30319b = conversationItem.getTitle();
            this.f30320c = conversationItem.getSelf();
            this.f30321d = conversationItem.getIcon();
            this.f30322e = conversationItem.isGroupConversation();
            this.f30324g = conversationItem.getConversationCallbackDelegate();
            this.f30323f = conversationItem.getMessages();
            this.f30325h = new ArrayList(conversationItem.getActions());
        }
    }

    public ConversationItem(C8705b c8705b) {
        String str = c8705b.f30318a;
        Objects.requireNonNull(str);
        this.mId = str;
        CarText carText = c8705b.f30319b;
        Objects.requireNonNull(carText);
        this.mTitle = carText;
        this.mSelf = validateSender(c8705b.f30320c);
        this.mIcon = c8705b.f30321d;
        this.mIsGroupConversation = c8705b.f30322e;
        List<CarMessage> listM743l = C0414e.m743l(c8705b.f30323f);
        Objects.requireNonNull(listM743l);
        List<CarMessage> list = listM743l;
        this.mMessages = list;
        C18623c.m24752g("Message list cannot be empty.", !list.isEmpty());
        InterfaceC8707b interfaceC8707b = c8705b.f30324g;
        Objects.requireNonNull(interfaceC8707b);
        this.mConversationCallbackDelegate = interfaceC8707b;
        this.mActions = C0414e.m743l(c8705b.f30325h);
    }

    public static C19660t validateSender(C19660t c19660t) {
        Objects.requireNonNull(c19660t);
        Objects.requireNonNull(c19660t.f63434a);
        Objects.requireNonNull(c19660t.f63437d);
        return c19660t;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && C13018p.m16741d(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public InterfaceC8707b getConversationCallbackDelegate() {
        return this.mConversationCallbackDelegate;
    }

    public CarIcon getIcon() {
        return this.mIcon;
    }

    public String getId() {
        return this.mId;
    }

    public List<CarMessage> getMessages() {
        return this.mMessages;
    }

    public C19660t getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(C13018p.m16745h(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        C19660t c19660t = new C19660t();
        c19660t.f63434a = "";
        c19660t.f63435b = null;
        c19660t.f63436c = null;
        c19660t.f63437d = null;
        c19660t.f63438e = false;
        c19660t.f63439f = false;
        this.mSelf = c19660t;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new C8704a());
        this.mActions = Collections.EMPTY_LIST;
    }
}
