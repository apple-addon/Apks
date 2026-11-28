package androidx.car.app.messaging.model;

import Bi.e;
import androidx.car.app.model.Action;
import androidx.car.app.model.CarIcon;
import androidx.car.app.model.CarText;
import androidx.car.app.model.i;
import com.apple.android.music.library3.librarypin.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p215k2.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ConversationItem implements i {
    private final List<Action> mActions;
    private final androidx.car.app.messaging.model.b mConversationCallbackDelegate;
    private final CarIcon mIcon;
    private final String mId;
    private final boolean mIsGroupConversation;
    private final List<CarMessage> mMessages;
    private final t mSelf;
    private final CarText mTitle;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.car.app.messaging.model.a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f29881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final CarText f29882b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final t f29883c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final CarIcon f29884d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f29885e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List<CarMessage> f29886f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final androidx.car.app.messaging.model.b f29887g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final ArrayList f29888h;

        public b(ConversationItem conversationItem) {
            this.f29881a = conversationItem.getId();
            this.f29882b = conversationItem.getTitle();
            this.f29883c = conversationItem.getSelf();
            this.f29884d = conversationItem.getIcon();
            this.f29885e = conversationItem.isGroupConversation();
            this.f29887g = conversationItem.getConversationCallbackDelegate();
            this.f29886f = conversationItem.getMessages();
            this.f29888h = new ArrayList(conversationItem.getActions());
        }
    }

    public ConversationItem(b bVar) {
        String str = bVar.f29881a;
        Objects.requireNonNull(str);
        this.mId = str;
        CarText carText = bVar.f29882b;
        Objects.requireNonNull(carText);
        this.mTitle = carText;
        this.mSelf = validateSender(bVar.f29883c);
        this.mIcon = bVar.f29884d;
        this.mIsGroupConversation = bVar.f29885e;
        List<CarMessage> listL = e.l(bVar.f29886f);
        Objects.requireNonNull(listL);
        List<CarMessage> list = listL;
        this.mMessages = list;
        p133g1.c.g("Message list cannot be empty.", !list.isEmpty());
        androidx.car.app.messaging.model.b bVar2 = bVar.f29887g;
        Objects.requireNonNull(bVar2);
        this.mConversationCallbackDelegate = bVar2;
        this.mActions = e.l(bVar.f29888h);
    }

    public static t validateSender(t tVar) {
        Objects.requireNonNull(tVar);
        Objects.requireNonNull(tVar.f61830a);
        Objects.requireNonNull(tVar.f61833d);
        return tVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConversationItem)) {
            return false;
        }
        ConversationItem conversationItem = (ConversationItem) obj;
        return Objects.equals(this.mId, conversationItem.mId) && Objects.equals(this.mTitle, conversationItem.mTitle) && Objects.equals(this.mIcon, conversationItem.mIcon) && p.d(getSelf(), conversationItem.getSelf()) && this.mIsGroupConversation == conversationItem.mIsGroupConversation && Objects.equals(this.mMessages, conversationItem.mMessages) && Objects.equals(this.mActions, conversationItem.mActions);
    }

    public List<Action> getActions() {
        return this.mActions;
    }

    public androidx.car.app.messaging.model.b getConversationCallbackDelegate() {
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

    public t getSelf() {
        return this.mSelf;
    }

    public CarText getTitle() {
        return this.mTitle;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(p.h(getSelf())), this.mId, this.mTitle, this.mIcon, Boolean.valueOf(this.mIsGroupConversation), this.mMessages, this.mActions);
    }

    public boolean isGroupConversation() {
        return this.mIsGroupConversation;
    }

    private ConversationItem() {
        this.mId = "";
        this.mTitle = new CarText.Builder("").build();
        t tVar = new t();
        tVar.f61830a = "";
        tVar.f61831b = null;
        tVar.f61832c = null;
        tVar.f61833d = null;
        tVar.f61834e = false;
        tVar.f61835f = false;
        this.mSelf = tVar;
        this.mIcon = null;
        this.mIsGroupConversation = false;
        this.mMessages = new ArrayList();
        this.mConversationCallbackDelegate = new ConversationCallbackDelegateImpl(new a());
        this.mActions = Collections.EMPTY_LIST;
    }
}
