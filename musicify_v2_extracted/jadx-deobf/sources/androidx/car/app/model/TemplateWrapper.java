package androidx.car.app.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import p195J3.C2446B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class TemplateWrapper {
    private int mCurrentTaskStep;
    private String mId;
    private boolean mIsRefresh;
    private InterfaceC8710A mTemplate;
    private List<TemplateInfo> mTemplateInfoForScreenStack;

    private TemplateWrapper(InterfaceC8710A interfaceC8710A, String str) {
        this.mTemplateInfoForScreenStack = new ArrayList();
        this.mTemplate = interfaceC8710A;
        this.mId = str;
    }

    public static TemplateWrapper copyOf(TemplateWrapper templateWrapper) {
        TemplateWrapper templateWrapperWrap = wrap(templateWrapper.getTemplate(), templateWrapper.getId());
        templateWrapperWrap.setRefresh(templateWrapper.isRefresh());
        templateWrapperWrap.setCurrentTaskStep(templateWrapper.getCurrentTaskStep());
        List<TemplateInfo> templateInfosForScreenStack = templateWrapper.getTemplateInfosForScreenStack();
        if (templateInfosForScreenStack != null) {
            templateWrapperWrap.setTemplateInfosForScreenStack(templateInfosForScreenStack);
        }
        return templateWrapperWrap;
    }

    private static String createRandomId() {
        return UUID.randomUUID().toString();
    }

    public static TemplateWrapper wrap(InterfaceC8710A interfaceC8710A) {
        return wrap(interfaceC8710A, createRandomId());
    }

    public int getCurrentTaskStep() {
        return this.mCurrentTaskStep;
    }

    public String getId() {
        String str = this.mId;
        Objects.requireNonNull(str);
        return str;
    }

    public InterfaceC8710A getTemplate() {
        InterfaceC8710A interfaceC8710A = this.mTemplate;
        Objects.requireNonNull(interfaceC8710A);
        return interfaceC8710A;
    }

    public List<TemplateInfo> getTemplateInfosForScreenStack() {
        List<TemplateInfo> list = this.mTemplateInfoForScreenStack;
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public boolean isRefresh() {
        return this.mIsRefresh;
    }

    public void setCurrentTaskStep(int i10) {
        this.mCurrentTaskStep = i10;
    }

    public void setId(String str) {
        this.mId = str;
    }

    public void setRefresh(boolean z10) {
        this.mIsRefresh = z10;
    }

    public void setTemplate(InterfaceC8710A interfaceC8710A) {
        this.mTemplate = interfaceC8710A;
    }

    public void setTemplateInfosForScreenStack(List<TemplateInfo> list) {
        this.mTemplateInfoForScreenStack = list;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[template: ");
        sb2.append(this.mTemplate);
        sb2.append(", ID: ");
        return C2446B.m3847a(sb2, this.mId, "]");
    }

    public static TemplateWrapper wrap(InterfaceC8710A interfaceC8710A, String str) {
        Objects.requireNonNull(interfaceC8710A);
        Objects.requireNonNull(str);
        return new TemplateWrapper(interfaceC8710A, str);
    }

    private TemplateWrapper() {
        this.mTemplateInfoForScreenStack = new ArrayList();
        this.mTemplate = null;
        this.mId = "";
    }
}
